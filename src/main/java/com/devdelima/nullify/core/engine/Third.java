package com.devdelima.nullify.core.engine;

public enum Third {
    DEFENSIVE,
    MIDDLE,
    ATTACKING;

    public Third mirrored(){
        return switch (this){
            case DEFENSIVE -> ATTACKING;
            case MIDDLE -> MIDDLE;
            case ATTACKING -> DEFENSIVE;
        };
    }
}
