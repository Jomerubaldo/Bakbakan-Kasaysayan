package com.bakbakan.entities;

import java.util.List;

public record BossData(
        String playerHeroId,
        String name,
        String weapon,
        String description,
        double maxHealth,
        double damageMultiplier,
        String primaryColor,
        String accentColor,
        String spriteId) {

    public static final String BOSS_ID = "final_boss";
    public static final double DEFAULT_BOSS_HEALTH = 120;
    public static final double DEFAULT_BOSS_DAMAGE_MULTIPLIER = 1.18;

    private static final List<BossData> ALL = List.of(
            new BossData(
                    "rizal",
                    "Governor-General Camilo de Polavieja",
                    "Saber & Rifle",
                    "He approved Rizal's death sentence. Under his orders, a firing "
                            + "squad executed the hero at Bagumbayan on December 30, 1896.",
                    DEFAULT_BOSS_HEALTH, DEFAULT_BOSS_DAMAGE_MULTIPLIER,
                    "#1E2A4D", "#D4AF37", "boss_polavieja"),
            new BossData(
                    "bonifacio",
                    "Mayor Lazaro Makapagal",
                    "Rifle & Bolo",
                    "He led the squad that shot Andres and Procopio Bonifacio at "
                            + "Maragondon on May 10, 1897, acting on the Council of War's "
                            + "orders.",
                    DEFAULT_BOSS_HEALTH, DEFAULT_BOSS_DAMAGE_MULTIPLIER,
                    "#5C6B7A", "#C0392B", "boss_makapagal"),
            new BossData(
                    "luna",
                    "Captain Pedro Janolino",
                    "Sword & Rifle",
                    "He captained the Presidential Guard that attacked General Luna "
                            + "at Cabanatuan on June 5, 1899. He was among the first to "
                            + "strike the general.",
                    DEFAULT_BOSS_HEALTH, DEFAULT_BOSS_DAMAGE_MULTIPLIER,
                    "#2E4A7A", "#E74C3C", "boss_janolino"),
            new BossData(
                    "mabini",
                    "General Arthur MacArthur",
                    "Saber & Rifle",
                    "As military governor, he exiled Mabini to Guam. No weapon killed "
                            + "Mabini—cholera defeated him after the exile.",
                    DEFAULT_BOSS_HEALTH, DEFAULT_BOSS_DAMAGE_MULTIPLIER,
                    "#6B6B4A", "#C9A227", "boss_macarthur"),
            new BossData(
                    "lapulapu",
                    "Ferdinand Magellan",
                    "Sword & Arquebus",
                    "He was defeated and killed at the Battle of Mactan on April 27, "
                            + "1521. Lapulapu's death is unrecorded, so Magellan stands "
                            + "as his legendary nemesis.",
                    DEFAULT_BOSS_HEALTH, DEFAULT_BOSS_DAMAGE_MULTIPLIER,
                    "#4A5560", "#C0392B", "boss_magellan"),
            new BossData(
                    "gregorio",
                    "Major Peyton C. March",
                    "Rifle & Saber",
                    "He led the American attackers at Tirad Pass on December 2, 1899. "
                            + "Del Pilar died covering Aguinaldo's retreat, struck by a "
                            + "bullet to the neck.",
                    DEFAULT_BOSS_HEALTH, DEFAULT_BOSS_DAMAGE_MULTIPLIER,
                    "#2E3B4A", "#C9A227", "boss_march"),
            new BossData(
                    "jacinto",
                    "General Elwell Otis",
                    "Rifle & Saber",
                    "As American military governor he pressed the war in which Jacinto "
                            + "fought and fell. Jacinto died of malaria in 1899, so Otis "
                            + "stands as his era's nemesis.",
                    DEFAULT_BOSS_HEALTH, DEFAULT_BOSS_DAMAGE_MULTIPLIER,
                    "#3A4A5A", "#D4AF37", "boss_otis"),
            new BossData(
                    "gabriela",
                    "Miguel Vicos",
                    "Bolo & Dagger",
                    "He helped assassinate Diego Silang in May 1763. Gabriela took up "
                            + "arms to avenge her husband, then was hanged at Vigan on "
                            + "September 20, 1763.",
                    DEFAULT_BOSS_HEALTH, DEFAULT_BOSS_DAMAGE_MULTIPLIER,
                    "#5A3A2A", "#C0392B", "boss_vicos"),
            new BossData(
                    "teresa",
                    "General Primo de Rivera",
                    "Rifle & Saber",
                    "He commanded the Spanish forces at the Battle of Sapong Hills in "
                            + "December 1898, where Magbanua's bolo troops won their "
                            + "decisive victory.",
                    DEFAULT_BOSS_HEALTH, DEFAULT_BOSS_DAMAGE_MULTIPLIER,
                    "#5C6B4A", "#C9A227", "boss_primo"),
            new BossData(
                    "marcelo",
                    "Fray Jose Rodriguez",
                    "Cross & Quill",
                    "The friar polemicist Del Pilar answered in the fiery pamphlet "
                            + "'Caiigat Cayo.' Their war of words defined the "
                            + "Propaganda Movement.",
                    DEFAULT_BOSS_HEALTH, DEFAULT_BOSS_DAMAGE_MULTIPLIER,
                    "#4A3A2A", "#D4AF37", "boss_rodriguez"),
            new BossData(
                    "melchora",
                    "Governor-General Ramon Blanco",
                    "Saber & Rifle",
                    "He placed the revolution under martial law and had Tandang Sora "
                            + "arrested and exiled to Guam in 1896. She endured and "
                            + "returned home in 1903.",
                    DEFAULT_BOSS_HEALTH, DEFAULT_BOSS_DAMAGE_MULTIPLIER,
                    "#1E2A4D", "#C9A227", "boss_blanco"),
            new BossData(
                    "marcela",
                    "Governor-General Basilio Augustin",
                    "Saber & Rifle",
                    "His government moved to deport her husband Felipe as a "
                            + "filibustero, forcing the family into Hong Kong exile "
                            + "where she sewed the first Philippine flag.",
                    DEFAULT_BOSS_HEALTH, DEFAULT_BOSS_DAMAGE_MULTIPLIER,
                    "#3A4A3A", "#D4AF37", "boss_augustin")
    );

    public static BossData forHero(HeroData hero) {
        if (hero != null) {
            for (BossData boss : ALL) {
                if (boss.playerHeroId.equals(hero.id())) {
                    return boss;
                }
            }
        }
        return ALL.get(0);
    }

    public HeroData toHeroData(HeroData playerHero) {
        return new HeroData(
                BOSS_ID,
                name,
                weapon,
                description,
                52, 72, 70, 50, 55,
                primaryColor,
                accentColor);
    }

    public EnemyData toEnemyData(HeroData playerHero) {
        return new EnemyData(name, toHeroData(playerHero),
                maxHealth, damageMultiplier, true, spriteId);
    }
}
