package com.fantasyraces.models;

import java.util.List;

public class Condition {

    public enum Trigger {
        BELOW_Y, ABOVE_Y,
        IS_DAYTIME, IS_NIGHTTIME,
        IN_WATER, ON_FIRE,
        IN_BIOME,       // matches any biome in the inline 'biomes' list
        BIOME_GROUP,    // matches any biome in a named group defined under 'biome-groups'
        WORLD_NAME,
        IN_NETHER,
        IN_END,
        IN_OVERWORLD,
        IN_COLD_BIOME   // built-in cold biome group
    }

    public enum SpecialEffect {
        NONE,
        SET_ON_FIRE,
        FREEZE,
        EXTINGUISH,
        DAMAGE
    }

    private final List<Trigger> triggers;
    private final double yValue;
    private final List<String> biomes;
    private final String worldName;
    private final String biomeGroup;   // name of a group from biome-groups config
    private final PassiveAbility effect;
    private final SpecialEffect specialEffect;
    private final double damageAmount;

    public Condition(List<Trigger> triggers, double yValue, List<String> biomes,
                     String worldName, String biomeGroup, PassiveAbility effect,
                     SpecialEffect specialEffect, double damageAmount) {
        this.triggers      = triggers != null ? triggers : List.of();
        this.yValue        = yValue;
        this.biomes        = biomes != null ? biomes : List.of();
        this.worldName     = worldName;
        this.biomeGroup    = biomeGroup;
        this.effect        = effect;
        this.specialEffect = specialEffect != null ? specialEffect : SpecialEffect.NONE;
        this.damageAmount  = damageAmount;
    }

    public List<Trigger> getTriggers()       { return triggers; }
    public double getYValue()                { return yValue; }
    public List<String> getBiomes()          { return biomes; }
    public String getWorldName()             { return worldName; }
    public String getBiomeGroup()            { return biomeGroup; }
    public PassiveAbility getEffect()        { return effect; }
    public SpecialEffect getSpecialEffect()  { return specialEffect; }
    public boolean hasSpecialEffect()        { return specialEffect != SpecialEffect.NONE; }
    public double getDamageAmount()          { return damageAmount; }
}
