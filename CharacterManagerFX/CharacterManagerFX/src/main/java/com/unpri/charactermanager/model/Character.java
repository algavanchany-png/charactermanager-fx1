package com.unpri.charactermanager.model;

public class Character {
    private static final int MIN_LEVEL = 1;
    private static final int MAX_LEVEL = 99;

    private final String name;
    private final CharacterType type;
    private final int level;

    public Character(String name, CharacterType type, int level) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama tidak boleh kosong.");
        }
        if (type == null) {
            throw new IllegalArgumentException("Role tidak boleh kosong.");
        }
        if (level < MIN_LEVEL || level > MAX_LEVEL) {
            throw new IllegalArgumentException(
                    "Level harus antara " + MIN_LEVEL + " dan " + MAX_LEVEL + ".");
        }
        this.name = name.trim();
        this.type = type;
        this.level = level;
    }

    public String getName() {
        return name;
    }

    public CharacterType getType() {
        return type;
    }

    public int getLevel() {
        return level;
    }

    public int getHitPoints() {
        return type.getBaseHitPoints() + level * 10;
    }

    public int getAttackPower() {
        return type.getBaseAttackPower() + level * 2;
    }
}
