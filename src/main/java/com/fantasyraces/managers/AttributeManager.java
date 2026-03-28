package com.fantasyraces.managers;

import com.fantasyraces.models.Race;
import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EquipmentSlotGroup;

import java.util.Map;

public class AttributeManager {

    private static final Map<String, NamespacedKey> KEYS = Map.ofEntries(
        Map.entry("max-health",                   new NamespacedKey("fantasyraces", "max_health")),
        Map.entry("damage",                       new NamespacedKey("fantasyraces", "damage")),
        Map.entry("attack-knockback",             new NamespacedKey("fantasyraces", "attack_knockback")),
        Map.entry("knockback-resistance",         new NamespacedKey("fantasyraces", "knockback_resistance")),
        Map.entry("explosion-knockback-resistance", new NamespacedKey("fantasyraces", "explosion_knockback_resistance")),
        Map.entry("attack-speed",                 new NamespacedKey("fantasyraces", "attack_speed")),
        Map.entry("armor",                        new NamespacedKey("fantasyraces", "armor")),
        Map.entry("armor-toughness",              new NamespacedKey("fantasyraces", "armor_toughness")),
        Map.entry("sweeping-damage",              new NamespacedKey("fantasyraces", "sweeping_damage")),
        Map.entry("speed",                        new NamespacedKey("fantasyraces", "speed")),
        Map.entry("scale",                        new NamespacedKey("fantasyraces", "scale")),
        Map.entry("jump-strength",                new NamespacedKey("fantasyraces", "jump_strength")),
        Map.entry("gravity",                      new NamespacedKey("fantasyraces", "gravity")),
        Map.entry("step-height",                  new NamespacedKey("fantasyraces", "step_height")),
        Map.entry("fall-damage-multiplier",       new NamespacedKey("fantasyraces", "fall_damage_multiplier")),
        Map.entry("safe-fall-distance",           new NamespacedKey("fantasyraces", "safe_fall_distance")),
        Map.entry("sneaking-speed",               new NamespacedKey("fantasyraces", "sneaking_speed")),
        Map.entry("movement-efficiency",          new NamespacedKey("fantasyraces", "movement_efficiency")),
        Map.entry("water-movement-efficiency",    new NamespacedKey("fantasyraces", "water_movement_efficiency")),
        Map.entry("luck",                         new NamespacedKey("fantasyraces", "luck")),
        Map.entry("mining-efficiency",            new NamespacedKey("fantasyraces", "mining_efficiency")),
        Map.entry("submerged-mining-speed",       new NamespacedKey("fantasyraces", "submerged_mining_speed")),
        Map.entry("oxygen-bonus",                 new NamespacedKey("fantasyraces", "oxygen_bonus")),
        Map.entry("block-break-speed",            new NamespacedKey("fantasyraces", "block_break_speed")),
        Map.entry("block-reach",                  new NamespacedKey("fantasyraces", "block_reach")),
        Map.entry("entity-reach",                 new NamespacedKey("fantasyraces", "entity_reach")),
        Map.entry("burning-time",                 new NamespacedKey("fantasyraces", "burning_time")),
        Map.entry("max-absorption",               new NamespacedKey("fantasyraces", "max_absorption"))
    );

    private record StatDef(Attribute attribute, AttributeModifier.Operation operation) {}

    private static final Map<String, StatDef> STAT_DEFS = Map.ofEntries(
        Map.entry("max-health",                   new StatDef(Attribute.MAX_HEALTH,                        AttributeModifier.Operation.ADD_NUMBER)),
        Map.entry("damage",                       new StatDef(Attribute.ATTACK_DAMAGE,                     AttributeModifier.Operation.ADD_SCALAR)),
        Map.entry("attack-knockback",             new StatDef(Attribute.ATTACK_KNOCKBACK,                  AttributeModifier.Operation.ADD_NUMBER)),
        Map.entry("knockback-resistance",         new StatDef(Attribute.KNOCKBACK_RESISTANCE,              AttributeModifier.Operation.ADD_NUMBER)),
        Map.entry("explosion-knockback-resistance", new StatDef(Attribute.EXPLOSION_KNOCKBACK_RESISTANCE,  AttributeModifier.Operation.ADD_NUMBER)),
        Map.entry("attack-speed",                 new StatDef(Attribute.ATTACK_SPEED,                      AttributeModifier.Operation.ADD_SCALAR)),
        Map.entry("armor",                        new StatDef(Attribute.ARMOR,                             AttributeModifier.Operation.ADD_NUMBER)),
        Map.entry("armor-toughness",              new StatDef(Attribute.ARMOR_TOUGHNESS,                   AttributeModifier.Operation.ADD_NUMBER)),
        Map.entry("sweeping-damage",              new StatDef(Attribute.SWEEPING_DAMAGE_RATIO,             AttributeModifier.Operation.ADD_SCALAR)),
        Map.entry("speed",                        new StatDef(Attribute.MOVEMENT_SPEED,                    AttributeModifier.Operation.ADD_SCALAR)),
        Map.entry("scale",                        new StatDef(Attribute.SCALE,                             AttributeModifier.Operation.MULTIPLY_SCALAR_1)),
        Map.entry("jump-strength",                new StatDef(Attribute.JUMP_STRENGTH,                     AttributeModifier.Operation.ADD_SCALAR)),
        Map.entry("gravity",                      new StatDef(Attribute.GRAVITY,                           AttributeModifier.Operation.ADD_NUMBER)),
        Map.entry("step-height",                  new StatDef(Attribute.STEP_HEIGHT,                       AttributeModifier.Operation.ADD_NUMBER)),
        Map.entry("fall-damage-multiplier",       new StatDef(Attribute.FALL_DAMAGE_MULTIPLIER,            AttributeModifier.Operation.ADD_SCALAR)),
        Map.entry("safe-fall-distance",           new StatDef(Attribute.SAFE_FALL_DISTANCE,                AttributeModifier.Operation.ADD_NUMBER)),
        Map.entry("sneaking-speed",               new StatDef(Attribute.SNEAKING_SPEED,                    AttributeModifier.Operation.ADD_SCALAR)),
        Map.entry("movement-efficiency",          new StatDef(Attribute.MOVEMENT_EFFICIENCY,               AttributeModifier.Operation.ADD_SCALAR)),
        Map.entry("water-movement-efficiency",    new StatDef(Attribute.WATER_MOVEMENT_EFFICIENCY,         AttributeModifier.Operation.ADD_SCALAR)),
        Map.entry("luck",                         new StatDef(Attribute.LUCK,                              AttributeModifier.Operation.ADD_NUMBER)),
        Map.entry("mining-efficiency",            new StatDef(Attribute.MINING_EFFICIENCY,                 AttributeModifier.Operation.ADD_SCALAR)),
        Map.entry("submerged-mining-speed",       new StatDef(Attribute.SUBMERGED_MINING_SPEED,            AttributeModifier.Operation.ADD_SCALAR)),
        Map.entry("oxygen-bonus",                 new StatDef(Attribute.OXYGEN_BONUS,                      AttributeModifier.Operation.ADD_NUMBER)),
        Map.entry("block-break-speed",            new StatDef(Attribute.BLOCK_BREAK_SPEED,                 AttributeModifier.Operation.ADD_SCALAR)),
        Map.entry("block-reach",                  new StatDef(Attribute.BLOCK_INTERACTION_RANGE,           AttributeModifier.Operation.ADD_NUMBER)),
        Map.entry("entity-reach",                 new StatDef(Attribute.ENTITY_INTERACTION_RANGE,          AttributeModifier.Operation.ADD_NUMBER)),
        Map.entry("burning-time",                 new StatDef(Attribute.BURNING_TIME,                      AttributeModifier.Operation.ADD_SCALAR)),
        Map.entry("max-absorption",               new StatDef(Attribute.MAX_ABSORPTION,                    AttributeModifier.Operation.ADD_NUMBER))
    );

    public static void applyRace(Player player, Race race) {
        removeRaceModifiers(player);
        if (race == null) return;

        for (Map.Entry<String, Double> entry : race.getStats().entrySet()) {
            String configKey = entry.getKey();
            double value     = entry.getValue();
            if (value == 0 && !configKey.equals("scale")) continue;

            StatDef def = STAT_DEFS.get(configKey);
            if (def == null) continue;

            AttributeInstance attr = player.getAttribute(def.attribute());
            if (attr == null) continue;

            // scale is absolute (e.g. 0.7 = 70% size), convert to modifier
            double modValue = configKey.equals("scale") ? (value - 1.0) : value;
            // max-health: config is in hearts, Bukkit uses HP (2 per heart)
            if (configKey.equals("max-health")) modValue = value * 2.0;

            NamespacedKey key = KEYS.get(configKey);
            attr.addModifier(new AttributeModifier(key, modValue, def.operation(), EquipmentSlotGroup.ANY));
        }

        // Clamp health after applying max-health modifier
        AttributeInstance health = player.getAttribute(Attribute.MAX_HEALTH);
        if (health != null && player.getHealth() > health.getValue()) {
            player.setHealth(health.getValue());
        }
    }

    public static void removeRaceModifiers(Player player) {
        for (Map.Entry<String, StatDef> entry : STAT_DEFS.entrySet()) {
            AttributeInstance attr = player.getAttribute(entry.getValue().attribute());
            if (attr == null) continue;
            NamespacedKey key = KEYS.get(entry.getKey());
            attr.getModifiers().stream()
                    .filter(m -> m.getKey().equals(key))
                    .findFirst()
                    .ifPresent(attr::removeModifier);
        }
    }
}
