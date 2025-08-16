public class AcmeCredit {
    private float credits;         // Number of credits
    private DateTime createdOn;  // DateTime when the credit was created

    // Constructor
    public AcmeCredit(int credits, DateTime createdOn) {
        this.credits = credits;
        this.createdOn = createdOn;
    }

    // Getters and Setters
    public float getCredits() {
        return credits;
    }

    public void setCredits(float credits) {
        this.credits = credits;
    }

    public DateTime getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(DateTime createdOn) {
        this.createdOn = createdOn;
    }
}
