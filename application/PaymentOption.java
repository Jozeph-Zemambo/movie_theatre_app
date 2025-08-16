public class PaymentOption {
    private String name;        // Name on the card
    private Address address;    // Billing address
    private String cardNumber;  // Card number

    // Constructor
    public PaymentOption(String name, Address address, String cardNumber) {
        this.name = name;
        this.address = address;
        this.cardNumber = cardNumber;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }
}
