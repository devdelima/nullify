package com.devdelima.nullify.core.domain;

import com.devdelima.nullify.core.exception.InvalidPlayerException;

public class Player {
    private final String name;
    private final Position position;
    private final int pace;
    private final int passing;
    private final int finishing;
    private final int marking;
    private final int positioning;
    private final int stamina;
    private final int goalkeeping;

    public Player(String name, Position position, int pace, int passing, int finishing, int marking, int positioning, int stamina, int goalkeeping) {
        if(name == null || name.isBlank()){
            throw new InvalidPlayerException("Invalid name");
        }

        if(position == null){
            throw new InvalidPlayerException("Invalid position");
        }

        if(pace < 0 || pace > 100){
            throw new InvalidPlayerException("Invalid pace");
        }

        if(passing < 0 || passing > 100){
            throw new InvalidPlayerException("Invalid passing");
        }

        if(finishing < 0 || finishing > 100){
            throw new InvalidPlayerException("Invalid finishing");
        }

        if(marking < 0 || marking > 100){
            throw new InvalidPlayerException("Invalid marking");
        }

        if(positioning < 0 || positioning > 100){
            throw new InvalidPlayerException("Invalid positioning");
        }

        if(stamina < 0 || stamina > 100){
            throw new InvalidPlayerException("Invalid stamina");
        }

        if(goalkeeping < 0 || goalkeeping > 100){
            throw new InvalidPlayerException("Invalid goalkeeping");
        }

        this.name = name;
        this.position = position;
        this.pace = pace;
        this.passing = passing;
        this.finishing = finishing;
        this.marking = marking;
        this.positioning = positioning;
        this.stamina = stamina;
        this.goalkeeping = goalkeeping;
    }

    public String getName() {
        return name;
    }

    public Position getPosition() {
        return position;
    }

    public int getPace() {
        return pace;
    }

    public int getPassing() {
        return passing;
    }

    public int getFinishing() {
        return finishing;
    }

    public int getMarking() {
        return marking;
    }

    public int getPositioning() {
        return positioning;
    }

    public int getStamina() {
        return stamina;
    }

    public int getGoalkeeping() {
        return goalkeeping;
    }
}
