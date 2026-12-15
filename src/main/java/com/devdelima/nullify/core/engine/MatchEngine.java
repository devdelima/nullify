package com.devdelima.nullify.core.engine;

import com.devdelima.nullify.core.domain.Player;
import com.devdelima.nullify.core.domain.Role;
import com.devdelima.nullify.core.domain.Tactic;
import com.devdelima.nullify.core.domain.Team;

import java.util.Map;
import java.util.Random;

public class MatchEngine {
    private static final double BASE_ADVANCE_PROBABILITY = 0.35;
    private static final double BASE_SHOT_PROBABILITY = 0.18;
    private static final double BASE_GOAL_PROBABILITY = 0.30;

    private final Random random;

    public MatchEngine(long seed) {
        this.random = new Random(seed);
    }

    public MatchResult simulate(Team homeTeam, Tactic homeTactic,
                                Team awayTeam, Tactic awayTactic) {
        int homeGoals = 0;
        int awayGoals = 0;
        boolean homePossession = true;
        PitchZone zone = PitchZone.MIDDLE_CENTER;

        for (int minute = 0; minute < 90; minute++) {
            Team attackingTeam = homePossession ? homeTeam : awayTeam;
            Team defendingTeam = homePossession ? awayTeam : homeTeam;
            Tactic attackingTactic = homePossession ? homeTactic : awayTactic;
            Tactic defendingTactic = homePossession ? awayTactic : homeTactic;

            if (zone.getThird() == Third.ATTACKING) {
                double shotProbability = BASE_SHOT_PROBABILITY
                        + (attackStrength(attackingTeam, Third.ATTACKING)
                        - defenseStrength(defendingTeam, Third.DEFENSIVE)) / 500.0;

                if (random.nextDouble() < clamp(shotProbability, 0.05, 0.45)) {
                    double goalProbability = BASE_GOAL_PROBABILITY
                            + (averageFinishing(attackingTeam)
                            - goalkeeperRating(defendingTeam)) / 400.0;

                    if (random.nextDouble() < clamp(goalProbability, 0.05, 0.70)) {
                        if (homePossession) {
                            homeGoals++;
                        } else {
                            awayGoals++;
                        }
                        homePossession = !homePossession;
                        zone = PitchZone.MIDDLE_CENTER;
                        continue;
                    }
                }
            }

            double advanceProbability = BASE_ADVANCE_PROBABILITY
                    + (attackStrength(attackingTeam, zone.getThird())
                    - defenseStrength(defendingTeam, zone.getThird().mirrored())) / 300.0
                    - defendingTactic.getPressingIntensity() / 1000.0
                    + widthBonus(attackingTactic, zone);

            if (random.nextDouble() < clamp(advanceProbability, 0.10, 0.70)) {
                zone = advance(zone);
            } else if (random.nextDouble() < 0.50) {
                homePossession = !homePossession;
                zone = zone.mirrored();
            }
        }

        return new MatchResult(homeGoals, awayGoals);
    }

    private PitchZone advance(PitchZone zone) {
        return switch (zone.getThird()) {
            case DEFENSIVE -> PitchZone.of(Third.MIDDLE, zone.getChannel());
            case MIDDLE -> PitchZone.of(Third.ATTACKING, zone.getChannel());
            case ATTACKING -> zone;
        };
    }

    private double widthBonus(Tactic tactic, PitchZone zone) {
        boolean wideChannel = zone.getChannel() != Channel.CENTER;
        double widthFactor = (tactic.getWidth() - 50) / 1000.0;
        return wideChannel ? widthFactor : -widthFactor;
    }

    private double attackStrength(Team team, Third third) {
        return averageFit(team, third);
    }

    private double defenseStrength(Team team, Third third) {
        return averageFit(team, third);
    }

    private double averageFit(Team team, Third third) {
        double total = 0;
        int count = 0;
        for (Map.Entry<Player, Role> entry : team.getStartingLineup().entrySet()) {
            if (roleThird(entry.getValue()) == third) {
                total += entry.getValue().fit(entry.getKey());
                count++;
            }
        }
        return count == 0 ? 50.0 : total / count;
    }

    private Third roleThird(Role role) {
        return switch (role) {
            case GOALKEEPER, BALL_PLAYING_CENTER_BACK, STOPPER_CENTER_BACK,
                 ATTACKING_FULL_BACK, DEFENSIVE_FULL_BACK -> Third.DEFENSIVE;
            case ANCHOR_MIDFIELDER, DEEP_LYING_PLAYMAKER, BOX_TO_BOX_MIDFIELDER -> Third.MIDDLE;
            case ATTACKING_MIDFIELDER, INVERTED_WINGER, TOUCHLINE_WINGER,
                 PRESSING_FORWARD, POACHER -> Third.ATTACKING;
        };
    }

    private double averageFinishing(Team team) {
        double total = 0;
        int count = 0;
        for (Map.Entry<Player, Role> entry : team.getStartingLineup().entrySet()) {
            if (roleThird(entry.getValue()) == Third.ATTACKING) {
                total += entry.getKey().getFinishing();
                count++;
            }
        }
        return count == 0 ? 50.0 : total / count;
    }

    private double goalkeeperRating(Team team) {
        for (Map.Entry<Player, Role> entry : team.getStartingLineup().entrySet()) {
            if (entry.getValue() == Role.GOALKEEPER) {
                return entry.getKey().getGoalkeeping();
            }
        }
        return 50.0;
    }

    private double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }
}