import java.util.ArrayList;
import java.util.List;

public class Bank {
    private float funds;
    private List<Receipt> paymentHistory;

    public Bank() {
        this.funds = 0;
        this.paymentHistory = new ArrayList<>();
    }

    public void addFunds(float amount) {
        this.funds += amount;
    }

    public float getFunds() {
        return funds;
    }

    public void addReceipt(Receipt receipt) {
        this.paymentHistory.add(receipt);
    }

    public List<Receipt> getPaymentHistory() {
        return paymentHistory;
    }
}
