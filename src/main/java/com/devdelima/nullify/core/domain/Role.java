package com.devdelima.nullify.core.domain;

public enum Role {
    GOALKEEPER(0.05, 0.15, 0.00, 0.00, 0.20, 0.00, 0.60),
    BALL_PLAYING_CENTER_BACK(0.10, 0.25, 0.00, 0.30, 0.25, 0.10, 0.00),
    STOPPER_CENTER_BACK(0.10, 0.05, 0.00, 0.45, 0.30, 0.10, 0.00),
    ATTACKING_FULL_BACK(0.30, 0.25, 0.05, 0.10, 0.10, 0.20, 0.00),
    DEFENSIVE_FULL_BACK(0.15, 0.15, 0.00, 0.35, 0.20, 0.15, 0.00),
    ANCHOR_MIDFIELDER(0.10, 0.20, 0.00, 0.35, 0.25, 0.10, 0.00),
    DEEP_LYING_PLAYMAKER(0.05, 0.45, 0.05, 0.10, 0.25, 0.10, 0.00),
    BOX_TO_BOX_MIDFIELDER(0.15, 0.25, 0.10, 0.15, 0.15, 0.20, 0.00),
    ATTACKING_MIDFIELDER(0.15, 0.35, 0.20, 0.00, 0.20, 0.10, 0.00),
    INVERTED_WINGER(0.25, 0.20,0.25, 0.00, 0.15, 0.15, 0.00),
    TOUCHLINE_WINGER(0.35, 0.25, 0.10, 0.00, 0.15, 0.15, 0.00),
    PRESSING_FORWARD(0.25, 0.10, 0.25, 0.15, 0.10, 0.15, 0.00),
    POACHER(0.10, 0.05, 0.45, 0.00, 0.30, 0.10, 0.00);

    private final double paceWeight;
    private final double passingWeight;
    private final double finishingWeight;
    private final double markingWeight;
    private final double positionWeight;
    private final double staminaWight;
    private final double goalkeepingWight;

    Role(double paceWeight, double passingWeight, double finishingWeight, double markingWeight, double positionWeight, double staminaWight, double goalkeepingWight) {
        this.paceWeight = paceWeight;
        this.passingWeight = passingWeight;
        this.finishingWeight = finishingWeight;
        this.markingWeight = markingWeight;
        this.positionWeight = positionWeight;
        this.staminaWight = staminaWight;
        this.goalkeepingWight = goalkeepingWight;
    }

    public double fit(Player player){
        return player.getPace() * paceWeight
                + player.getPassing() * passingWeight
                + player.getFinishing() * finishingWeight
                + player.getMarking() * markingWeight
                + player.getPositioning() * positionWeight
                + player.getStamina() * staminaWight
                + player.getGoalkeeping() * goalkeepingWight;
    }
}
