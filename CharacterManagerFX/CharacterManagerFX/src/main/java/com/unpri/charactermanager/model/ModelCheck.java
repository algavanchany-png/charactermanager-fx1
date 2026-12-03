package com.unpri.charactermanager.model;

public class ModelCheck {
    private static int failed = 0;

    public static void main(String[] args) {
        CharacterManager m = new CharacterManager();

        check("daftar kosong -> rata-rata 0", m.getAverageLevel() == 0);
        check("tambah karakter valid", m.addCharacter(new Character("Aria", CharacterType.MAGE, 10)));
        check("nama duplikat ditolak", !m.addCharacter(new Character("aria", CharacterType.WARRIOR, 5)));
        check("isNameTaken true", m.isNameTaken("Aria"));
        m.addCharacter(new Character("Bram", CharacterType.WARRIOR, 20));
        check("total = 2", m.getTotalCharacters() == 2);
        check("rata-rata level = 15", m.getAverageLevel() == 15.0);
        check("level 0 ditolak", throwsIae(() -> new Character("X", CharacterType.MAGE, 0)));
        check("level 100 ditolak", throwsIae(() -> new Character("X", CharacterType.MAGE, 100)));
        check("nama kosong ditolak", throwsIae(() -> new Character("  ", CharacterType.MAGE, 5)));
        check("role null ditolak", throwsIae(() -> new Character("X", null, 5)));

        System.out.println(failed == 0 ? "SEMUA CEK LULUS" : failed + " CEK GAGAL");
    }

    private static void check(String label, boolean ok) {
        System.out.println((ok ? "[OK]     " : "[GAGAL] ") + label);
        if (!ok) {
            failed++;
        }
    }

    private static boolean throwsIae(Runnable r) {
        try {
            r.run();
            return false;
        } catch (IllegalArgumentException e) {
            return true;
        }
    }
}
