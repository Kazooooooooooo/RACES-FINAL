package com.fantasyraces.models;

import java.util.Collections;
import java.util.List;
import java.util.Map;

public class Race {

    private final String id;
    private final String displayName;
    private final String description;
    private final String iconMaterial;
    private final String luckPermsGroup;
    private final Map<String, Double> stats;   // config key -> value
    private final List<PassiveAbility> passives;
    private final List<Condition> conditions;

    public Race(String id, String displayName, String description, String iconMaterial,
                String luckPermsGroup, Map<String, Double> stats,
                List<PassiveAbility> passives, List<Condition> conditions) {
        this.id            = id;
        this.displayName   = displayName;
        this.description   = description;
        this.iconMaterial  = iconMaterial;
        this.luckPermsGroup = luckPermsGroup;
        this.stats         = stats != null ? stats : Collections.emptyMap();
        this.passives      = passives;
        this.conditions    = conditions;
    }

    public String getId()              { return id; }
    public String getDisplayName()     { return displayName; }
    public String getDescription()     { return description; }
    public String getIconMaterial()    { return iconMaterial; }
    public String getLuckPermsGroup()  { return luckPermsGroup; }
    public Map<String, Double> getStats() { return stats; }
    public List<PassiveAbility> getPassives()   { return passives; }
    public List<Condition> getConditions()      { return conditions; }

    // Convenience helpers used elsewhere
    public double getStat(String key)  { return stats.getOrDefault(key, 0.0); }
    public double getMaxHealthBonus()  { return getStat("max-health"); }
    public double getSpeedModifier()   { return getStat("speed"); }
    public double getDamageModifier()  { return getStat("damage"); }
    public double getKnockbackResistance() { return getStat("knockback-resistance"); }
    public double getScale()           { return stats.getOrDefault("scale", 1.0); }
}
