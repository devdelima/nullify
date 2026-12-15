package com.devdelima.nullify.core.domain;

import com.devdelima.nullify.core.exception.InvalidTeamException;

import java.util.HashSet;
import java.util.List;
import java.util.Map;

public class Team {
    private final String name;
    private final List<Player> squad;
    private final Map<Player, Role> startingLineup;

    public Team(String name, List<Player> squad, Map<Player, Role> startingLineup) {
        if(name == null || name.isBlank()){
            throw new InvalidTeamException("Name invalid");
        }

        if(squad == null || startingLineup == null){
            throw new InvalidTeamException("Squad and starting lineup invalid");
        }

        if(startingLineup.size() != 11){
            throw new InvalidTeamException("Starting lineup size invalid");
        }

        long goalkeepers = startingLineup.values().stream()
                .filter(role -> role == Role.GOALKEEPER)
                .count();

        if(goalkeepers != 1){
            throw new InvalidTeamException("Starting lineup must have exactly 1 goalkeeper");
        }

        if(!new HashSet<>(squad).containsAll(startingLineup.keySet())){
            throw new InvalidTeamException("Every starter must belong to the squad");
        }

        this.name = name;
        this.squad = List.copyOf(squad);
        this.startingLineup = Map.copyOf(startingLineup);
    }

    public String getName() {
        return name;
    }

    public List<Player> getSquad() {
        return squad;
    }

    public Map<Player, Role> getStartingLineup() {
        return startingLineup;
    }
}
