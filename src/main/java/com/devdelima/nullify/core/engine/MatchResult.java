package com.devdelima.nullify.core.engine;

public class MatchResult {
    private final int homeGoals;
    private final int awayGoals;

    public MatchResult(int homeGoals, int awayGoals) {
        if(homeGoals < 0 || awayGoals < 0){
            throw new IllegalArgumentException("Goals must not be negative");
        }

        this.homeGoals = homeGoals;
        this.awayGoals = awayGoals;
    }

    public int getHomeGoals() {
        return homeGoals;
    }

    public int getAwayGoals() {
        return awayGoals;
    }
}
