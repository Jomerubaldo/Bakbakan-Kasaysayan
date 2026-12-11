package com.bakbakan.entities;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class SkinCatalog {

    private static final Map<String, Map<SkinSlot, List<Skin>>> BY_HERO =
            new LinkedHashMap<>();
    private static final Map<String, Skin> BY_ID = new HashMap<>();

    static {
        add(
                new Skin("rizal_outfit_default", "Ilustrado Coat", SkinSlot.OUTFIT,
                        "rizal", 0, "#23262d", "#e8dcb0", "#2f2f36", "#F4C542"),
                new Skin("rizal_outfit_barong", "Barong Tagalog", SkinSlot.OUTFIT,
                        "rizal", 60, "#efe6d2", "#c9b57a", "#1d2733", "#F4C542"),
                new Skin("rizal_outfit_navy", "Reformist Navy", SkinSlot.OUTFIT,
                        "rizal", 90, "#1f3b63", "#9fc6ff", "#152538", "#7fb6ff"),
                new Skin("rizal_weapon_default", "Noli Book", SkinSlot.WEAPON,
                        "rizal", 0, "#f5f0e1", "#b8b0a0", "#F4C542", "#8a7a5a"),
                new Skin("rizal_weapon_gilded", "Gilded Noli", SkinSlot.WEAPON,
                        "rizal", 80, "#d4af37", "#5a3a12", "#fff4c8", "#3a2a10"),
                new Skin("rizal_boots_default", "Black Shoes", SkinSlot.BOOTS,
                        "rizal", 0, "#191a1f", "#0e0e12", "#F4C542", "#191a1f"),
                new Skin("rizal_boots_leather", "Leather Brogues", SkinSlot.BOOTS,
                        "rizal", 50, "#6b3f22", "#3a2010", "#d9c9a0", "#4a2a14"),

                new Skin("bonifacio_outfit_default", "Katipunan Attire", SkinSlot.OUTFIT,
                        "bonifacio", 0, "#efe6d2", "#b03a2e", "#9e2b25", "#b03a2e"),
                new Skin("bonifacio_outfit_red", "Katipunan Red", SkinSlot.OUTFIT,
                        "bonifacio", 60, "#c0392b", "#f4c542", "#6e1f1a", "#f4c542"),
                new Skin("bonifacio_outfit_supremo", "Supremo Black", SkinSlot.OUTFIT,
                        "bonifacio", 90, "#2a2320", "#e74c3c", "#17120f", "#e74c3c"),
                new Skin("bonifacio_weapon_default", "Bolo", SkinSlot.WEAPON,
                        "bonifacio", 0, "#d9dee8", "#7a4a2a", "#b03a2e", "#3a2a1e"),
                new Skin("bonifacio_weapon_gold", "Gintong Bolo", SkinSlot.WEAPON,
                        "bonifacio", 80, "#d4af37", "#4a2a12", "#fff0a0", "#2a1a10"),
                new Skin("bonifacio_boots_default", "Revolution Boots", SkinSlot.BOOTS,
                        "bonifacio", 0, "#3a2a1e", "#241810", "#b03a2e", "#2a1a10"),
                new Skin("bonifacio_boots_leather", "Leather Boots", SkinSlot.BOOTS,
                        "bonifacio", 50, "#5a3418", "#2e1a0c", "#f4c542", "#3a2010"),

                new Skin("luna_outfit_default", "General Uniform", SkinSlot.OUTFIT,
                        "luna", 0, "#25335e", "#d4af37", "#1e2a4d", "#d4af37"),
                new Skin("luna_outfit_dress", "Dress Blues", SkinSlot.OUTFIT,
                        "luna", 60, "#2f4f8f", "#cfd8e6", "#1b2b4a", "#9fc6ff"),
                new Skin("luna_outfit_black", "Artillery Black", SkinSlot.OUTFIT,
                        "luna", 90, "#26262c", "#d4af37", "#17171b", "#f4c542"),
                new Skin("luna_weapon_default", "Saber", SkinSlot.WEAPON,
                        "luna", 0, "#d9dee8", "#c8a24a", "#8f98a8", "#2a2320"),
                new Skin("luna_weapon_gold", "Gilded Saber", SkinSlot.WEAPON,
                        "luna", 80, "#d4af37", "#f4c542", "#6a4a10", "#2a1a10"),
                new Skin("luna_boots_default", "General Boots", SkinSlot.BOOTS,
                        "luna", 0, "#14161c", "#0a0b10", "#d4af37", "#14161c"),
                new Skin("luna_boots_leather", "Field Boots", SkinSlot.BOOTS,
                        "luna", 50, "#3a2a1e", "#1e140c", "#c8a24a", "#2a1a10"),

                new Skin("mabini_outfit_default", "Statesman Suit", SkinSlot.OUTFIT,
                        "mabini", 0, "#1c1c24", "#f2efe6", "#22222a", "#f0e68c"),
                new Skin("mabini_outfit_gray", "Diplomat Gray", SkinSlot.OUTFIT,
                        "mabini", 60, "#4a4a55", "#d9d9e0", "#2c2c33", "#f0e68c"),
                new Skin("mabini_outfit_barong", "Barong Ivory", SkinSlot.OUTFIT,
                        "mabini", 90, "#efe6d2", "#c9b57a", "#1d2028", "#f4c542"),
                new Skin("mabini_weapon_default", "Cane & Quill", SkinSlot.WEAPON,
                        "mabini", 0, "#7a4a2a", "#f0e68c", "#f0e68c", "#3a2a1e"),
                new Skin("mabini_weapon_gold", "Gilded Cane", SkinSlot.WEAPON,
                        "mabini", 80, "#2a1a10", "#d4af37", "#fff0a0", "#1a1008"),
                new Skin("mabini_boots_default", "Statesman Shoes", SkinSlot.BOOTS,
                        "mabini", 0, "#141418", "#0a0a0c", "#f0e68c", "#141418"),
                new Skin("mabini_boots_leather", "Leather Shoes", SkinSlot.BOOTS,
                        "mabini", 50, "#4a3020", "#291a10", "#d9c9a0", "#39220f"),

                new Skin("lapulapu_outfit_default", "Mactan Warrior", SkinSlot.OUTFIT,
                        "lapulapu", 0, "#c98a58", "#d4af37", "#c98a58", "#F4C542"),
                new Skin("lapulapu_outfit_chief", "Mactan Chief", SkinSlot.OUTFIT,
                        "lapulapu", 60, "#8a2a1e", "#f4c542", "#5a2a1e", "#f4c542"),
                new Skin("lapulapu_outfit_sea", "Sea Warrior", SkinSlot.OUTFIT,
                        "lapulapu", 90, "#1b6f8f", "#9fe0ff", "#124a5a", "#9fe0ff"),
                new Skin("lapulapu_weapon_default", "Kampilan", SkinSlot.WEAPON,
                        "lapulapu", 0, "#d9dee8", "#7a4a2a", "#d4af37", "#3a2a1e"),
                new Skin("lapulapu_weapon_gold", "Gintong Kampilan", SkinSlot.WEAPON,
                        "lapulapu", 80, "#d4af37", "#3a2a10", "#fff0a0", "#2a1a10"),
                new Skin("lapulapu_boots_default", "Barefoot", SkinSlot.BOOTS,
                        "lapulapu", 0, "#c98a58", "#a06a40", "#F4C542", "#c98a58"),
                new Skin("lapulapu_boots_war", "War Boots", SkinSlot.BOOTS,
                        "lapulapu", 50, "#4a2a1a", "#291710", "#d4af37", "#3a2012")
        );
    }

    private SkinCatalog() {
    }

    private static void add(Skin... skins) {
        for (Skin skin : skins) {
            BY_ID.put(skin.id(), skin);
            BY_HERO.computeIfAbsent(skin.heroId(), key -> new EnumMap<>(SkinSlot.class))
                    .computeIfAbsent(skin.slot(), key -> new ArrayList<>())
                    .add(skin);
        }
    }

    public static boolean hasHero(String heroId) {
        return heroId != null && BY_HERO.containsKey(heroId);
    }

    public static List<Skin> skinsFor(String heroId, SkinSlot slot) {
        Map<SkinSlot, List<Skin>> slots = BY_HERO.get(heroId);
        if (slots == null) {
            return List.of();
        }
        return slots.getOrDefault(slot, List.of());
    }

    public static Skin defaultSkin(String heroId, SkinSlot slot) {
        for (Skin skin : skinsFor(heroId, slot)) {
            if (skin.isDefault()) {
                return skin;
            }
        }
        List<Skin> skins = skinsFor(heroId, slot);
        return skins.isEmpty() ? null : skins.get(0);
    }

    public static Skin byId(String id) {
        return id == null ? null : BY_ID.get(id);
    }
}
