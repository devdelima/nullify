package com.devdelima.nullify.core.engine;

import com.devdelima.nullify.core.domain.Tactic;
import com.devdelima.nullify.core.domain.Team;

import java.util.Random;

public class MatchEngine {
    private final Random random;

    public MatchEngine(long seed){
        this.random = new Random(seed);
    }

    public MatchResult simulate(Team homeTeam, Tactic homeTactic,
                                Team awayTeam, Tactic awayTactic){
        int homeGoals = 0;
        int awayGoals = 0;
        boolean homePossession = true;
        PitchZone zone = PitchZone.MIDDLE_CENTER;

        for(int minute = 0; minute < 90; minute++){
            // Part 2 plugs in here: advance, turnover, shot
        }

        return new MatchResult(homeGoals, awayGoals);
    }
}
