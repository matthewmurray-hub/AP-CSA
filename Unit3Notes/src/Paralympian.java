public class Paralympian {

    // Attributes
    private String name;
    private String sport;
    private LimbProfile limbProfile;
    private static int numParalympians = 0;

    // Default constructor
    public Paralympian() {
        name = "Unknown";
        sport = "Unknown";
        limbProfile = new LimbProfile();
        numParalympians++;
    }

    // Parameterized constructor
    public Paralympian(String name, String sport, LimbProfile limbProfile) {
        this.name = name;
        this.sport = sport;

        // Creates a separate copy of the LimbProfile object
        this.limbProfile = new LimbProfile(
            limbProfile.getRightLegMissing(),
            limbProfile.getLeftLegMissing(),
            limbProfile.getRightArmMissing(),
            limbProfile.getLeftArmMissing()
        );
        numParalympians++;
    }

    // Copy constructor
    public Paralympian(Paralympian other) {
        this.name = other.name;
        this.sport = other.sport;
        this.limbProfile = new LimbProfile(other.limbProfile);
        numParalympians++;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getSport() {
        return sport;
    }

    public LimbProfile getLimbProfile() {
        return new LimbProfile(
            limbProfile.getRightLegMissing(),
            limbProfile.getLeftLegMissing(),
            limbProfile.getRightArmMissing(),
            limbProfile.getLeftArmMissing()
        );
    }

    public static int getNumParalympians() {
        return numParalympians;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setSport(String sport) {
        this.sport = sport;
    }

    public void setLimbProfile(LimbProfile limbProfile) {
        this.limbProfile = new LimbProfile(
            limbProfile.getRightLegMissing(),
            limbProfile.getLeftLegMissing(),
            limbProfile.getRightArmMissing(),
            limbProfile.getLeftArmMissing()
        );
    }

    // toString
    public String toString() {
        return "Name: " + name
             + ", Sport: " + sport
             + ", Limbs: [" + limbProfile.toString() + "]";
    }

    // equals
    public boolean equals(Paralympian other) {
        return this.name.equals(other.name)
            && this.sport.equals(other.sport)
            && this.limbProfile.equals(other.limbProfile);
    }
}
