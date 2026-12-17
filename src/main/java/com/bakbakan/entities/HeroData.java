package com.bakbakan.entities;

import java.util.List;

public record HeroData(
        String id,
        String name,
        String weapon,
        String description,
        double speed,
        double damage,
        double range,
        double defense,
        double manaRegen,
        String primaryColor,
        String accentColor) {

    public static final HeroData DUMMY = new HeroData(
            "dummy",
            "Training Dummy",
            "None",
            "A stationary practice opponent.",
            0, 0, 0, 0, 0,
            "#5a6478", "#c0392b");

    public static final List<HeroData> ALL = List.of(
            new HeroData(
                    "rizal",
                    "Jose Rizal",
                    "Book",
                    "A calm reformist who strikes from afar with books and ink.",
                    55, 60, 90, 40, 70,
                    "#2E5E8C", "#F4C542"),
            new HeroData(
                    "bonifacio",
                    "Andres Bonifacio",
                    "Bolo",
                    "A fiery revolutionary who closes distance fast with bolo and flag.",
                    85, 70, 35, 50, 65,
                    "#B03A2E", "#F5B041"),
            new HeroData(
                    "luna",
                    "Antonio Luna",
                    "Sword & Rifle",
                    "A disciplined general with heavy sword strikes and rifle fire.",
                    45, 90, 65, 65, 55,
                    "#3B5BA5", "#C0392B"),
            new HeroData(
                    "mabini",
                    "Apolinario Mabini",
                    "Cane & Quill",
                    "A tactical genius who controls space with cane and quill.",
                    60, 55, 70, 45, 100,
                    "#2E8B57", "#F0E68C"),
            new HeroData(
                    "lapulapu",
                    "Lapulapu",
                    "Kampilan",
                    "A steadfast chieftain who shrugs off blows and rules the shore.",
                    40, 80, 50, 95, 60,
                    "#8B4513", "#F4C542"),
            new HeroData(
                    "gregorio",
                    "Gregorio del Pilar",
                    "Pistol & Bolo",
                    "A daring young general who strikes fast with pistol and bolo, "
                            + "holding the mountain pass to the last.",
                    78, 74, 68, 48, 62,
                    "#2E4A6E", "#E8C24A"),
            new HeroData(
                    "jacinto",
                    "Emilio Jacinto",
                    "Bolo & Quill",
                    "The Brains of the Katipunan, a lightning tactician with bolo "
                            + "and pen.",
                    74, 64, 72, 42, 92,
                    "#3A2440", "#E0B84C"),
            new HeroData(
                    "gabriela",
                    "Gabriela Silang",
                    "Bolo & Kris",
                    "La Generala, who took up her husband's cause and rode at the "
                            + "head of her troops.",
                    86, 76, 45, 50, 60,
                    "#8A2A3A", "#E8C24A"),
            new HeroData(
                    "teresa",
                    "Teresa Magbanua",
                    "Bolo",
                    "The Visayan Joan of Arc, leading bolo cavalry on horseback "
                            + "against the colonizers.",
                    82, 72, 48, 58, 64,
                    "#3B5BA5", "#E8C24A"),
            new HeroData(
                    "marcelo",
                    "Marcelo H. del Pilar",
                    "Pen & Newspaper",
                    "Plaridel, the fierce propagandist who bombards from afar with "
                            + "pen and press.",
                    66, 62, 86, 45, 88,
                    "#2E5E8C", "#F4C542"),
            new HeroData(
                    "melchora",
                    "Melchora Aquino",
                    "Bolo & Rosary",
                    "Tandang Sora, the Mother of the Katipunan, steadfast and "
                            + "unshaken in the face of exile.",
                    52, 66, 50, 70, 75,
                    "#8A4A2A", "#F4C542"),
            new HeroData(
                    "marcela",
                    "Marcela Agoncillo",
                    "Shears & Needle",
                    "The Mother of the Philippine Flag, precise and proud with "
                            + "needle and shears.",
                    60, 58, 60, 52, 85,
                    "#B03A2E", "#F4C542")
    );

    public static HeroData byId(String id) {
        for (HeroData hero : ALL) {
            if (hero.id.equals(id)) {
                return hero;
            }
        }
        return null;
    }
}
