package com.devdelima.nullify.core.engine;

public enum PitchZone {
    DEFENSIVE_LEFT(Third.DEFENSIVE, Channel.LEFT),
    DEFENSIVE_CENTER(Third.DEFENSIVE, Channel.CENTER),
    DEFENSIVE_RIGHT(Third.DEFENSIVE, Channel.RIGHT),
    MIDDLE_LEFT(Third.MIDDLE, Channel.LEFT),
    MIDDLE_CENTER(Third.MIDDLE, Channel.CENTER),
    MIDDLE_RIGHT(Third.MIDDLE, Channel.RIGHT),
    ATTACKING_LEFT(Third.ATTACKING, Channel.LEFT),
    ATTACKING_CENTER(Third.ATTACKING, Channel.CENTER),
    ATTACKING_RIGHT(Third.ATTACKING, Channel.RIGHT);

    private final Third third;
    private final Channel channel;

    PitchZone(Third third, Channel channel){
        this.third = third;
        this.channel = channel;
    }

    public Third getThird() {
        return third;
    }

    public Channel getChannel() {
        return channel;
    }

    public PitchZone mirrored(){
        return of(third.mirrored(), channel.mirrored());
    }

    public static PitchZone of(Third third, Channel channel){
        for(PitchZone zone : values()){
            if(zone.third == third && zone.channel == channel){
                return zone;
            }
        }
        throw new IllegalArgumentException("No zone for " + third + " / " + channel);
    }
}
