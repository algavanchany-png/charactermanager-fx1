package com.unpri.charactermanager.model;

public enum CharacterType {
    WARRIOR(120, 10),
    MAGE(80, 15),
    ARCHER(90, 12);

    private final int baseHitPoints;
    private final int baseAttackPower;

    CharacterType(int baseHitPoints, int baseAttackPower) {
        this.baseHitPoints = baseHitPoints;
        this.baseAttackPower = baseAttackPower;
    }

    public int getBaseHitPoints() {
        return baseHitPoints;
    }

    public int getBaseAttackPower() {
        return baseAttackPower;
    }
}
