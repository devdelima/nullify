package com.devdelima.nullify.core.domain;

import com.devdelima.nullify.core.exception.InvalidTacticException;

public class Tactic {
    private final Formation formation;
    private final int defensiveLineHeight;
    private final int pressingIntensity;
    private final int width;

    public Tactic(Formation formation, int defensiveLineHeight, int pressingIntensity, int width) {
        if(formation == null){
            throw new InvalidTacticException("Formation invalid");
        }

        if(defensiveLineHeight < 0 || defensiveLineHeight > 100){
            throw new InvalidTacticException("Defensive line height invalid");
        }

        if(pressingIntensity < 0 || pressingIntensity > 100){
            throw new InvalidTacticException("Pressing intensity invalid");
        }

        if(width < 0 || width > 100){
            throw new InvalidTacticException("Width invalid");
        }

        this.formation = formation;
        this.defensiveLineHeight = defensiveLineHeight;
        this.pressingIntensity = pressingIntensity;
        this.width = width;
    }

    public Formation getFormation() {
        return formation;
    }

    public int getDefensiveLineHeight() {
        return defensiveLineHeight;
    }

    public int getPressingIntensity() {
        return pressingIntensity;
    }

    public int getWidth() {
        return width;
    }
}
