package com.fantasyraces.models;

import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.potion.PotionEffectType;

/**
 * Represents a potion effect applied as a passive or condition effect.
 * The type string is resolved directly against Bukkit's PotionEffectType registry,
 * so every vanilla effect is supported without needing a custom enum.
 *
 * Examples: SPEED, SLOWNESS, HASTE, MINING_FATIGUE, STRENGTH, JUMP_BOOST,
 *           NAUSEA, REGENERATION, RESISTANCE, FIRE_RESISTANCE, WATER_BREATHING,
 *           INVISIBILITY, BLINDNESS, NIGHT_VISION, HUNGER, WEAKNESS, POISON,
 *           WITHER, HEALTH_BOOST, ABSORPTION, SATURATION, GLOWING, LEVITATION,
 *           LUCK, UNLUCK, SLOW_FALLING, CONDUIT_POWER, DOLPHINS_GRACE,
 *           BAD_OMEN, HERO_OF_THE_VILLAGE, DARKNESS, TRIAL_OMEN, RAID_OMEN,
 *           WIND_CHARGED, WEAVING, OOZING, INFESTED
 */
public class PassiveAbility {

    private final String typeName;  // raw config string e.g. "STRENGTH"
    private final int amplifier;
    private PotionEffectType resolved; // cached

    public PassiveAbility(String typeName, int amplifier) {
        this.typeName   = typeName.toUpperCase();
        this.amplifier  = amplifier;
    }

    public String getTypeName()   { return typeName; }
    public int getAmplifier()     { return amplifier; }

    /**
     * Resolves the PotionEffectType from Bukkit's registry.
     * Supports both modern names (REGENERATION) and legacy aliases (REGEN).
     * Returns null if unrecognised — callers should handle null gracefully.
     */
    public PotionEffectType toBukkitType() {
        if (resolved != null) return resolved;

        // Apply legacy name aliases so old config values still work
        String key = switch (typeName) {
            case "REGEN"          -> "REGENERATION";
            case "NIGHT_VISION"   -> "NIGHT_VISION";
            case "FIRE_RESISTANCE"-> "FIRE_RESISTANCE";
            case "WATER_BREATHING"-> "WATER_BREATHING";
            case "SLOW_FALLING"   -> "SLOW_FALLING";
            case "MINING_FATIGUE" -> "MINING_FATIGUE";
            case "JUMP_BOOST"     -> "JUMP_BOOST";
            case "BAD_OMEN"       -> "BAD_OMEN";
            case "HERO_OF_THE_VILLAGE" -> "HERO_OF_THE_VILLAGE";
            default               -> typeName;
        };

        NamespacedKey nk = NamespacedKey.minecraft(key.toLowerCase());
        resolved = Registry.EFFECT.get(nk);
        return resolved;
    }

    public boolean isValid() {
        return toBukkitType() != null;
    }
}
