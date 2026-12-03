public class ParalympianDemo {
    public static void main(String[] args) {

        // ===== TEST 1: Creating objects =====
        System.out.println("===== TEST 1: Creating objects =====");
        LimbProfile profile1 = new LimbProfile(true, false, false, false);
        LimbProfile profile2 = new LimbProfile(true, true, false, false);
        Paralympian athlete1 = new Paralympian("Maya Torres", "Track", profile1);
        Paralympian athlete2 = new Paralympian("Leo Park", "Wheelchair Basketball", profile2);
        System.out.println("Created 2 LimbProfile objects and 2 Paralympian objects.");

        // ===== TEST 2: Printing objects with toString =====
        System.out.println();
        System.out.println("===== TEST 2: Printing objects with toString =====");
        System.out.println("profile1: " + profile1.toString());
        System.out.println("profile2: " + profile2.toString());
        System.out.println("athlete1: " + athlete1.toString());
        System.out.println("athlete2: " + athlete2.toString());

        // ===== TEST 3: Getters =====
        System.out.println();
        System.out.println("===== TEST 3a: Getters =====");
        System.out.println("profile1 right leg missing: " + profile1.getRightLegMissing());
        System.out.println("profile1 left leg missing: " + profile1.getLeftLegMissing());
        System.out.println("profile1 right arm missing: " + profile1.getRightArmMissing());
        System.out.println("profile1 left arm missing: " + profile1.getLeftArmMissing());
        System.out.println("athlete1 name: " + athlete1.getName());
        System.out.println("athlete1 sport: " + athlete1.getSport());
        System.out.println("athlete1 limb profile: " + athlete1.getLimbProfile());

        // ===== TEST 3: Setters =====
        System.out.println();
        System.out.println("===== TEST 3b: Setters =====");
        LimbProfile profile3 = new LimbProfile(true, false, false, true);
        System.out.println("profile3 before setters: " + profile3);
        profile3.setRightLegMissing(false);
        profile3.setLeftLegMissing(true);
        profile3.setRightArmMissing(true);
        profile3.setLeftArmMissing(false);
        System.out.println("profile3 after setters:  " + profile3);

        System.out.println("athlete2 before setters: " + athlete2);
        athlete2.setName("Sam Rivera");
        athlete2.setSport("Para Cycling");
        athlete2.setLimbProfile(profile3);
        System.out.println("athlete2 after setters:  " + athlete2);

        // ===== TEST 4: equals =====
        System.out.println();
        System.out.println("===== TEST 4: equals =====");
        LimbProfile profile1Twin = new LimbProfile(true, false, false, false);
        System.out.println("profile1 equals profile1Twin (same values, different objects): "
                + profile1.equals(profile1Twin));
        System.out.println("profile1 equals profile2 (different values): "
                + profile1.equals(profile2));
        Paralympian athlete1Twin = new Paralympian("Maya Torres", "Track", profile1Twin);
        System.out.println("athlete1 equals athlete1Twin (same values, different objects): "
                + athlete1.equals(athlete1Twin));
        System.out.println("athlete1 equals athlete2 (different values): "
                + athlete1.equals(athlete2));

        // ===== TEST 5: Copy constructor =====
        System.out.println();
        System.out.println("===== TEST 5: Copy constructor =====");
        LimbProfile profileCopy = new LimbProfile(profile1);
        profileCopy.setLeftArmMissing(true);
        System.out.println("Changed ONLY profileCopy's left arm.");
        System.out.println("profile1:    " + profile1);
        System.out.println("profileCopy: " + profileCopy);

        Paralympian athleteCopy = new Paralympian(athlete1);
        athleteCopy.setSport("Swimming");
        athleteCopy.setLimbProfile(new LimbProfile(false, false, true, true));
        System.out.println("Changed ONLY athleteCopy's sport and limb profile.");
        System.out.println("athlete1:    " + athlete1);
        System.out.println("athleteCopy: " + athleteCopy);

        // ===== TEST 6: Changing profile1 after giving it to athlete1 =====
        System.out.println();
        System.out.println("===== TEST 6: Changing profile1 after giving it to athlete1 =====");
        System.out.println("athlete1 before: " + athlete1);
        profile1.setRightArmMissing(true);
        System.out.println("Changed profile1's right arm to true.");
        System.out.println("profile1 now:    " + profile1);
        System.out.println("athlete1 after:  " + athlete1);
        System.out.println("(athlete1 did not change because the constructor stored a copy)");

        // ===== TEST 7: Static method =====
        System.out.println();
        System.out.println("===== TEST 7: Static method =====");
        System.out.println("Number of Paralympian objects created: "
                + Paralympian.getNumParalympians());
    }
}
