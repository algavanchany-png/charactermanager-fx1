package com.unpri.charactermanager.model;

import java.util.ArrayList;
import java.util.List;

public class CharacterManager {
    private final List<Character> characters = new ArrayList<>();

    public boolean isNameTaken(String name) {
        if (name == null) {
            return false;
        }
        String target = name.trim();
        for (Character c : characters) {
            if (c.getName().equalsIgnoreCase(target)) {
                return true;
            }
        }
        return false;
    }

    public boolean addCharacter(Character character) {
        if (character == null || isNameTaken(character.getName())) {
            return false;
        }
        return characters.add(character);
    }

    public List<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    public int getTotalCharacters() {
        return characters.size();
    }

    /**
     * Menghitung rata-rata level semua karakter.
     *
     * @return rata-rata level, atau 0 jika daftar kosong
     */
    public double getAverageLevel() {
        if (characters.isEmpty()) {
            return 0;
        }
        int sum = 0;
        for (Character c : characters) {
            sum += c.getLevel();
        }
        return (double) sum / characters.size();
    }
}
