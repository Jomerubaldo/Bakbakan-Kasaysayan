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
                        "lapulapu", 50, "#4a2a1a", "#291710", "#d4af37", "#3a2012"),

                new Skin("gregorio_outfit_default", "Rayadillo Uniform", SkinSlot.OUTFIT,
                        "gregorio", 0, "#2E4A6E", "#E8C24A", "#1E3450", "#E8C24A"),
                new Skin("gregorio_outfit_red", "Tirad Crimson", SkinSlot.OUTFIT,
                        "gregorio", 60, "#7A1F1F", "#E8C24A", "#4A1414", "#F4C542"),
                new Skin("gregorio_outfit_black", "Night Raider", SkinSlot.OUTFIT,
                        "gregorio", 90, "#22262E", "#C9A227", "#14171C", "#E8C24A"),
                new Skin("gregorio_weapon_default", "Pistol & Bolo", SkinSlot.WEAPON,
                        "gregorio", 0, "#D9DEE8", "#7A4A2A", "#E8C24A", "#3A2A1E"),
                new Skin("gregorio_weapon_gold", "Gilded Pair", SkinSlot.WEAPON,
                        "gregorio", 80, "#D4AF37", "#3A2A10", "#FFF0A0", "#2A1A10"),
                new Skin("gregorio_boots_default", "Field Boots", SkinSlot.BOOTS,
                        "gregorio", 0, "#2A2320", "#141014", "#E8C24A", "#2A2320"),
                new Skin("gregorio_boots_leather", "Leather Boots", SkinSlot.BOOTS,
                        "gregorio", 50, "#6B3F22", "#3A2010", "#D9C9A0", "#4A2A14"),

                new Skin("jacinto_outfit_default", "Katipunan Scholar", SkinSlot.OUTFIT,
                        "jacinto", 0, "#3A2440", "#E0B84C", "#241830", "#E0B84C"),
                new Skin("jacinto_outfit_red", "Utak ng Katipunan", SkinSlot.OUTFIT,
                        "jacinto", 60, "#7A1F2A", "#E0B84C", "#4A1418", "#F4C542"),
                new Skin("jacinto_outfit_ivory", "Kartilya Ivory", SkinSlot.OUTFIT,
                        "jacinto", 90, "#EFE6D2", "#C9B57A", "#3A2440", "#E0B84C"),
                new Skin("jacinto_weapon_default", "Bolo & Quill", SkinSlot.WEAPON,
                        "jacinto", 0, "#D9DEE8", "#7A4A2A", "#F5F0E1", "#3A2A1E"),
                new Skin("jacinto_weapon_gold", "Gilded Pen", SkinSlot.WEAPON,
                        "jacinto", 80, "#D4AF37", "#3A2A10", "#FFF0A0", "#2A1A10"),
                new Skin("jacinto_boots_default", "Scholar Shoes", SkinSlot.BOOTS,
                        "jacinto", 0, "#1C1C24", "#0E0E12", "#E0B84C", "#1C1C24"),
                new Skin("jacinto_boots_leather", "Leather Shoes", SkinSlot.BOOTS,
                        "jacinto", 50, "#4A3020", "#291A10", "#D9C9A0", "#39220F"),

                new Skin("gabriela_outfit_default", "La Generala", SkinSlot.OUTFIT,
                        "gabriela", 0, "#8A2A3A", "#E8C24A", "#5A1A26", "#E8C24A"),
                new Skin("gabriela_outfit_ilocana", "Ilocana Dress", SkinSlot.OUTFIT,
                        "gabriela", 60, "#B03A2E", "#F4C542", "#7A1F1F", "#F4C542"),
                new Skin("gabriela_outfit_black", "Mourning Black", SkinSlot.OUTFIT,
                        "gabriela", 90, "#2A2228", "#C9A227", "#17121A", "#E8C24A"),
                new Skin("gabriela_weapon_default", "Bolo & Kris", SkinSlot.WEAPON,
                        "gabriela", 0, "#D9DEE8", "#7A4A2A", "#E8C24A", "#3A2A1E"),
                new Skin("gabriela_weapon_gold", "Gintong Kris", SkinSlot.WEAPON,
                        "gabriela", 80, "#D4AF37", "#3A2A10", "#FFF0A0", "#2A1A10"),
                new Skin("gabriela_boots_default", "Riding Boots", SkinSlot.BOOTS,
                        "gabriela", 0, "#3A2A1E", "#241810", "#E8C24A", "#2A1A10"),
                new Skin("gabriela_boots_leather", "Leather Boots", SkinSlot.BOOTS,
                        "gabriela", 50, "#6B3F22", "#3A2010", "#D9C9A0", "#4A2A14"),

                new Skin("teresa_outfit_default", "Bolo Battalion", SkinSlot.OUTFIT,
                        "teresa", 0, "#3B5BA5", "#E8C24A", "#24386B", "#E8C24A"),
                new Skin("teresa_outfit_red", "Cavalry Red", SkinSlot.OUTFIT,
                        "teresa", 60, "#A3171B", "#E8C24A", "#6E1013", "#F4C542"),
                new Skin("teresa_outfit_white", "Joan of Arc", SkinSlot.OUTFIT,
                        "teresa", 90, "#EFE6D2", "#3B5BA5", "#C9B57A", "#E8C24A"),
                new Skin("teresa_weapon_default", "Bolo", SkinSlot.WEAPON,
                        "teresa", 0, "#D9DEE8", "#7A4A2A", "#E8C24A", "#3A2A1E"),
                new Skin("teresa_weapon_gold", "Gintong Bolo", SkinSlot.WEAPON,
                        "teresa", 80, "#D4AF37", "#3A2A10", "#FFF0A0", "#2A1A10"),
                new Skin("teresa_boots_default", "Riding Boots", SkinSlot.BOOTS,
                        "teresa", 0, "#2A2320", "#141014", "#E8C24A", "#2A2320"),
                new Skin("teresa_boots_leather", "Leather Boots", SkinSlot.BOOTS,
                        "teresa", 50, "#6B3F22", "#3A2010", "#D9C9A0", "#4A2A14"),

                new Skin("marcelo_outfit_default", "Ilustrado Coat", SkinSlot.OUTFIT,
                        "marcelo", 0, "#23262D", "#E8DCB0", "#2F2F36", "#F4C542"),
                new Skin("marcelo_outfit_barong", "Barong Tagalog", SkinSlot.OUTFIT,
                        "marcelo", 60, "#EFE6D2", "#C9B57A", "#1D2733", "#F4C542"),
                new Skin("marcelo_outfit_navy", "Plaridel Navy", SkinSlot.OUTFIT,
                        "marcelo", 90, "#1F3B63", "#9FC6FF", "#152538", "#7FB6FF"),
                new Skin("marcelo_weapon_default", "Pen & Diario", SkinSlot.WEAPON,
                        "marcelo", 0, "#F5F0E1", "#7A4A2A", "#F4C542", "#3A2A1E"),
                new Skin("marcelo_weapon_gold", "Gilded Quill", SkinSlot.WEAPON,
                        "marcelo", 80, "#D4AF37", "#5A3A12", "#FFF4C8", "#3A2A10"),
                new Skin("marcelo_boots_default", "Black Shoes", SkinSlot.BOOTS,
                        "marcelo", 0, "#191A1F", "#0E0E12", "#F4C542", "#191A1F"),
                new Skin("marcelo_boots_leather", "Leather Brogues", SkinSlot.BOOTS,
                        "marcelo", 50, "#6B3F22", "#3A2010", "#D9C9A0", "#4A2A14"),

                new Skin("melchora_outfit_default", "Tandang Sora", SkinSlot.OUTFIT,
                        "melchora", 0, "#8A4A2A", "#F4C542", "#5A2E1A", "#F4C542"),
                new Skin("melchora_outfit_baro", "Baro at Saya", SkinSlot.OUTFIT,
                        "melchora", 60, "#B03A2E", "#F4C542", "#7A1F1F", "#F4C542"),
                new Skin("melchora_outfit_ivory", "Katipunan Ivory", SkinSlot.OUTFIT,
                        "melchora", 90, "#EFE6D2", "#C9B57A", "#8A4A2A", "#F4C542"),
                new Skin("melchora_weapon_default", "Bolo & Rosary", SkinSlot.WEAPON,
                        "melchora", 0, "#D9DEE8", "#7A4A2A", "#F4C542", "#3A2A1E"),
                new Skin("melchora_weapon_gold", "Gilded Rosary", SkinSlot.WEAPON,
                        "melchora", 80, "#D4AF37", "#3A2A10", "#FFF0A0", "#2A1A10"),
                new Skin("melchora_boots_default", "Wooden Clogs", SkinSlot.BOOTS,
                        "melchora", 0, "#3A2A1E", "#241810", "#F4C542", "#2A1A10"),
                new Skin("melchora_boots_leather", "Leather Shoes", SkinSlot.BOOTS,
                        "melchora", 50, "#6B3F22", "#3A2010", "#D9C9A0", "#4A2A14"),

                new Skin("marcela_outfit_default", "Flag Maker", SkinSlot.OUTFIT,
                        "marcela", 0, "#B03A2E", "#F4C542", "#7A1F1F", "#F4C542"),
                new Skin("marcela_outfit_baro", "Baro't Saya", SkinSlot.OUTFIT,
                        "marcela", 60, "#EFE6D2", "#C9B57A", "#B03A2E", "#F4C542"),
                new Skin("marcela_outfit_blue", "Taal Blue", SkinSlot.OUTFIT,
                        "marcela", 90, "#1F3B63", "#F4C542", "#152538", "#7FB6FF"),
                new Skin("marcela_weapon_default", "Shears & Needle", SkinSlot.WEAPON,
                        "marcela", 0, "#D9DEE8", "#7A4A2A", "#F4C542", "#3A2A1E"),
                new Skin("marcela_weapon_gold", "Gilded Needle", SkinSlot.WEAPON,
                        "marcela", 80, "#D4AF37", "#3A2A10", "#FFF0A0", "#2A1A10"),
                new Skin("marcela_boots_default", "Slippers", SkinSlot.BOOTS,
                        "marcela", 0, "#3A2A1E", "#241810", "#F4C542", "#2A1A10"),
                new Skin("marcela_boots_leather", "Leather Shoes", SkinSlot.BOOTS,
                        "marcela", 50, "#6B3F22", "#3A2010", "#D9C9A0", "#4A2A14")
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
