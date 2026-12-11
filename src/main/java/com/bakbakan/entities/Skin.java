package com.bakbakan.entities;

public record Skin(
        String id,
        String name,
        SkinSlot slot,
        String heroId,
        int cost,
        String colorA,
        String colorB,
        String colorC,
        String colorD) {

    public boolean isDefault() {
        return id != null && id.endsWith("_default");
    }
}
