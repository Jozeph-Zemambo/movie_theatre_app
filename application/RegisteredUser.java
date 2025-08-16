public class RegisteredUser extends User {
    private PaymentOption creditCard;  // Credit card details
    private PaymentOption debitCard;   // Debit card details
    private static final double ANNUAL_FEE = 20.0;

    // Constructor
    public RegisteredUser(String username, String password, PaymentOption creditCard, PaymentOption debitCard) {
        super(username, password);
        this.creditCard = creditCard;
        this.debitCard = debitCard;
    }

    // Getters and Setters
    public PaymentOption getCreditCard() {
        return creditCard;
    }

    public void setCreditCard(PaymentOption creditCard) {
        this.creditCard = creditCard;
    }

    public PaymentOption getDebitCard() {
        return debitCard;
    }

    public void setDebitCard(PaymentOption debitCard) {
        this.debitCard = debitCard;
    }

    public double getAnnualFee() {
        return ANNUAL_FEE;
    }
}
