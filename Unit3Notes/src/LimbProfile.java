public class LimbProfile {

    // Attributes
    private boolean rightLegMissing;
    private boolean leftLegMissing;
    private boolean rightArmMissing;
    private boolean leftArmMissing;

    // Default constructor
    public LimbProfile() {
        rightLegMissing = false;
        leftLegMissing = false;
        rightArmMissing = false;
        leftArmMissing = false;
    }

    // Parameterized constructor
    public LimbProfile(boolean rightLegMissing, boolean leftLegMissing,
                       boolean rightArmMissing, boolean leftArmMissing) {
        this.rightLegMissing = rightLegMissing;
        this.leftLegMissing = leftLegMissing;
        this.rightArmMissing = rightArmMissing;
        this.leftArmMissing = leftArmMissing;
    }
    // Copy constructor
    public LimbProfile(LimbProfile other) {
        this.rightLegMissing = other.getRightLegMissing();
        this.leftLegMissing = other.getLeftLegMissing();
        this.rightArmMissing = other.getRightArmMissing();
        this.leftArmMissing = other.getLeftArmMissing();
    }
    // Getters
    public boolean getRightLegMissing() {
        return rightLegMissing;
    }

    public boolean getLeftLegMissing() {
        return leftLegMissing;
    }

    public boolean getRightArmMissing() {
        return rightArmMissing;
    }

    public boolean getLeftArmMissing() {
        return leftArmMissing;
    }

    // Setters
    public void setRightLegMissing(boolean rightLegMissing) {
        this.rightLegMissing = rightLegMissing;
    }

    public void setLeftLegMissing(boolean leftLegMissing) {
        this.leftLegMissing = leftLegMissing;
    }

    public void setRightArmMissing(boolean rightArmMissing) {
        this.rightArmMissing = rightArmMissing;
    }

    public void setLeftArmMissing(boolean leftArmMissing) {
        this.leftArmMissing = leftArmMissing;
    }
    // toString
    public String toString() {
        return "Right leg missing: " + rightLegMissing
             + ", Left leg missing: " + leftLegMissing
             + ", Right arm missing: " + rightArmMissing
             + ", Left arm missing: " + leftArmMissing;
    }

    // equals
    public boolean equals(LimbProfile other) {
        return this.rightLegMissing == other.getRightLegMissing()
            && this.leftLegMissing == other.getLeftLegMissing()
            && this.rightArmMissing == other.getRightArmMissing()
            && this.leftArmMissing == other.getLeftArmMissing();
    }
}
