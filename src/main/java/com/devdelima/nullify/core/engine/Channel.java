package com.devdelima.nullify.core.engine;

public enum Channel {
    LEFT,
    CENTER,
    RIGHT;

    public Channel mirrored(){
        return switch (this){
            case LEFT -> RIGHT;
            case CENTER -> CENTER;
            case RIGHT -> LEFT;
        };
    }
}
