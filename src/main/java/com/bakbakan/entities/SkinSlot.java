package com.bakbakan.entities;

public enum SkinSlot {
    OUTFIT("Outfit"),
    WEAPON("Weapon"),
    BOOTS("Boots");

    private final String label;

    SkinSlot(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }
}
