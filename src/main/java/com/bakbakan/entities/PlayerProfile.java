package com.bakbakan.entities;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.StringJoiner;

public final class PlayerProfile {

    private static final String FILE_NAME = "profile.properties";
    private static PlayerProfile instance;

    private final Path file;
    private final Set<String> owned = new HashSet<>();
    private final Map<String, String> equipped = new HashMap<>();
    private final Map<String, String> preview = new HashMap<>();

    private int coins;

    private PlayerProfile() {
        this.file = Paths.get(System.getProperty("user.home"), ".bakbakan", FILE_NAME);
        load();
    }

    public static synchronized PlayerProfile get() {
        if (instance == null) {
            instance = new PlayerProfile();
        }
        return instance;
    }

    public int getCoins() {
        return coins;
    }

    public void addCoins(int amount) {
        if (amount <= 0) {
            return;
        }
        coins += amount;
        save();
    }

    public boolean isOwned(Skin skin) {
        return skin != null && (skin.isDefault() || owned.contains(skin.id()));
    }

    public boolean canAfford(Skin skin) {
        return skin != null && coins >= skin.cost();
    }

    public boolean buy(Skin skin) {
        if (skin == null || isOwned(skin)) {
            return true;
        }
        if (coins < skin.cost()) {
            return false;
        }
        coins -= skin.cost();
        owned.add(skin.id());
        save();
        return true;
    }

    public boolean equip(Skin skin) {
        if (skin == null || !isOwned(skin)) {
            return false;
        }
        equipped.put(key(skin.heroId(), skin.slot()), skin.id());
        save();
        return true;
    }

    public boolean isEquipped(Skin skin) {
        if (skin == null) {
            return false;
        }
        String id = equippedId(skin.heroId(), skin.slot());
        if (id == null) {
            Skin fallback = SkinCatalog.defaultSkin(skin.heroId(), skin.slot());
            id = fallback == null ? null : fallback.id();
        }
        return skin.id().equals(id);
    }

    public Skin equipped(String heroId, SkinSlot slot) {
        String id = previewId(heroId, slot);
        if (id == null) {
            id = equippedId(heroId, slot);
        }
        Skin skin = SkinCatalog.byId(id);
        return skin != null ? skin : SkinCatalog.defaultSkin(heroId, slot);
    }

    public void setPreview(String heroId, SkinSlot slot, String skinId) {
        if (heroId == null || slot == null || skinId == null) {
            return;
        }
        preview.put(key(heroId, slot), skinId);
    }

    public void clearPreview() {
        preview.clear();
    }

    private String equippedId(String heroId, SkinSlot slot) {
        if (heroId == null || slot == null) {
            return null;
        }
        return equipped.get(key(heroId, slot));
    }

    private String previewId(String heroId, SkinSlot slot) {
        if (heroId == null || slot == null) {
            return null;
        }
        return preview.get(key(heroId, slot));
    }

    private static String key(String heroId, SkinSlot slot) {
        return heroId + "|" + slot.name();
    }

    private void load() {
        if (!Files.exists(file)) {
            return;
        }
        Properties properties = new Properties();
        try (InputStream in = Files.newInputStream(file)) {
            properties.load(in);
        } catch (IOException ignored) {
            return;
        }
        try {
            coins = Math.max(0, Integer.parseInt(properties.getProperty("coins", "0")));
        } catch (NumberFormatException ignored) {
            coins = 0;
        }
        owned.clear();
        for (String id : properties.getProperty("owned", "").split(",")) {
            if (!id.isBlank()) {
                owned.add(id.trim());
            }
        }
        equipped.clear();
        for (String name : properties.stringPropertyNames()) {
            if (name.startsWith("equipped.")) {
                equipped.put(name.substring("equipped.".length()),
                        properties.getProperty(name));
            }
        }
    }

    private void save() {
        Properties properties = new Properties();
        properties.setProperty("coins", Integer.toString(coins));
        StringJoiner joiner = new StringJoiner(",");
        for (String id : owned) {
            joiner.add(id);
        }
        properties.setProperty("owned", joiner.toString());
        for (Map.Entry<String, String> entry : equipped.entrySet()) {
            properties.setProperty("equipped." + entry.getKey(), entry.getValue());
        }
        try {
            Files.createDirectories(file.getParent());
            try (OutputStream out = Files.newOutputStream(file)) {
                properties.store(out, "Bakbakan-Kasaysayan profile");
            }
        } catch (IOException ignored) {
            // A failed save must never break gameplay.
        }
    }
}
