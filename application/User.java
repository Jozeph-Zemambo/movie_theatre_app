import java.util.ArrayList;
import java.util.List;

public abstract class User {
    protected String username;
    protected String password;
    protected List<AcmeCredit> acmeCredits; // Stores AcmeCredits for the user.
    protected List<Receipt> paymentHistory;

    // Constructor
    public User(String username, String password) {
        this.username = username; //email!!!
        this.password = password;
        this.acmeCredits = new ArrayList<>();
        this.paymentHistory = new ArrayList<>();
    }

    // Add a credit to the user's AcmeCredits
    public void addAcmeCredit(int credits, DateTime dateTime) {
        this.acmeCredits.add(new AcmeCredit(credits, dateTime));
    }

    // Getters and Setters
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<AcmeCredit> getAcmeCredits() {
        return acmeCredits;
    }

    public void setAcmeCredits(List<AcmeCredit> acmeCredits) {
        this.acmeCredits = acmeCredits;
    }

    public void addReceipt(Receipt receipt) {
        this.paymentHistory.add(receipt);
    }
}
