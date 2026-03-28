package com.fantasyraces.managers;

import com.fantasyraces.FantasyRaces;
import com.fantasyraces.models.Condition;
import com.fantasyraces.models.PassiveAbility;
import com.fantasyraces.models.Race;
import org.bukkit.configuration.ConfigurationSection;

import java.util.*;

public class RaceManager {

    private final FantasyRaces plugin;
    private final Map<String, Race> races = new LinkedHashMap<>();

    public RaceManager(FantasyRaces plugin) {
        this.plugin = plugin;
    }

    public void loadRaces() {
        races.clear();

        ConfigurationSection racesSection = plugin.getConfig().getConfigurationSection("races");
        if (racesSection == null) {
            plugin.getLogger().warning("No 'races' section found in config.yml!");
            return;
        }

        for (String id : racesSection.getKeys(false)) {
            ConfigurationSection rs = racesSection.getConfigurationSection(id);
            if (rs == null) continue;

            try {
                Race race = parseRace(id, rs);
                races.put(id.toLowerCase(), race);
            } catch (Exception e) {
                plugin.getLogger().warning("Failed to load race '" + id + "': " + e.getMessage());
            }
        }

        plugin.getLogger().info("Loaded " + races.size() + " race(s).");
    }

    private Race parseRace(String id, ConfigurationSection rs) {
        String displayName = rs.getString("display-name", id);
        String description = rs.getString("description", "");
        String icon        = rs.getString("icon", "STONE");
        String lpGroup     = rs.getString("luckperms-group", null);

        // Parse all stats generically — any key present in the stats block is loaded
        Map<String, Double> stats = new java.util.LinkedHashMap<>();
        ConfigurationSection statsSection = rs.getConfigurationSection("stats");
        if (statsSection != null) {
            for (String key : statsSection.getKeys(false)) {
                stats.put(key, statsSection.getDouble(key, 0.0));
            }
        }

        List<PassiveAbility> passives = new ArrayList<>();
        List<?> passiveList = rs.getList("passives", Collections.emptyList());
        for (Object obj : passiveList) {
            if (obj instanceof Map<?, ?> map) {
                PassiveAbility pa = parseAbility(map);
                if (pa != null) passives.add(pa);
            }
        }

        List<Condition> conditions = new ArrayList<>();
        List<?> conditionList = rs.getList("conditions", Collections.emptyList());
        for (Object obj : conditionList) {
            if (obj instanceof Map<?, ?> map) {
                Condition c = parseCondition(map);
                if (c != null) conditions.add(c);
            }
        }

        return new Race(id.toLowerCase(), displayName, description, icon,
                lpGroup, stats, passives, conditions);
    }

    @SuppressWarnings("unchecked")
    private PassiveAbility parseAbility(Map<?, ?> map) {
        String typeName = (String) map.get("type");
        if (typeName == null) return null;
        int amp = map.containsKey("amp") ? ((Number) map.get("amp")).intValue() : 0;
        PassiveAbility ability = new PassiveAbility(typeName, amp);
        if (!ability.isValid()) {
            plugin.getLogger().warning("Unknown potion effect type: '" + typeName + "' — skipping. Check the config docs for valid effect names.");
            return null;
        }
        return ability;
    }

    @SuppressWarnings("unchecked")
    private Condition parseCondition(Map<?, ?> map) {
        String effectName        = (String) map.get("effect");
        String specialEffectName = (String) map.get("special-effect");

        if (effectName == null && specialEffectName == null) {
            plugin.getLogger().warning("A condition has no effect or special-effect — skipping.");
            return null;
        }

        try {
            // Support both single trigger: "trigger: ABOVE_Y"
            // and compound triggers: "triggers: [ABOVE_Y, IS_DAYTIME]"
            List<Condition.Trigger> triggers = new ArrayList<>();
            if (map.containsKey("triggers")) {
                List<String> triggerNames = (List<String>) map.get("triggers");
                for (String tn : triggerNames) {
                    try {
                        triggers.add(Condition.Trigger.valueOf(tn.toUpperCase()));
                    } catch (IllegalArgumentException e) {
                        plugin.getLogger().warning("Unknown trigger: " + tn);
                    }
                }
            } else if (map.containsKey("trigger")) {
                String triggerName = (String) map.get("trigger");
                triggers.add(Condition.Trigger.valueOf(triggerName.toUpperCase()));
            } else {
                plugin.getLogger().warning("Condition has no trigger or triggers field — skipping.");
                return null;
            }

            if (triggers.isEmpty()) return null;

            // Parse potion effect (optional)
            PassiveAbility effect = null;
            if (effectName != null) {
                int amp = map.containsKey("amp") ? ((Number) map.get("amp")).intValue() : 0;
                PassiveAbility candidate = new PassiveAbility(effectName, amp);
                if (candidate.isValid()) {
                    effect = candidate;
                } else {
                    plugin.getLogger().warning("Unknown potion effect type in condition: '" + effectName + "' — skipping effect.");
                }
            }

            // Parse special effect (optional)
            Condition.SpecialEffect specialEffect = Condition.SpecialEffect.NONE;
            if (specialEffectName != null) {
                try {
                    specialEffect = Condition.SpecialEffect.valueOf(specialEffectName.toUpperCase());
                } catch (IllegalArgumentException e) {
                    plugin.getLogger().warning("Unknown special-effect type: " + specialEffectName);
                }
            }

            double yValue      = map.containsKey("value")  ? ((Number) map.get("value")).doubleValue()  : 0;
            double damage      = map.containsKey("damage")  ? ((Number) map.get("damage")).doubleValue() : 0;
            String world       = (String) map.getOrDefault("world", null);
            List<String> biomes = map.containsKey("biomes") ? (List<String>) map.get("biomes") : Collections.emptyList();

            return new Condition(triggers, yValue, biomes, world, effect, specialEffect, damage);
        } catch (IllegalArgumentException e) {
            plugin.getLogger().warning("Invalid condition: " + e.getMessage());
            return null;
        }
    }

    public Race getRace(String id) {
        return id == null ? null : races.get(id.toLowerCase());
    }

    public Collection<Race> getAllRaces() {
        return Collections.unmodifiableCollection(races.values());
    }

    public int getRaceCount() {
        return races.size();
    }

    public boolean raceExists(String id) {
        return races.containsKey(id.toLowerCase());
    }
}
