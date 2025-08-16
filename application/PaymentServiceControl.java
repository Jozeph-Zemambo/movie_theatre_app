import java.util.Date;
import java.util.List;

public class PaymentServiceControl {
    private static int receiptIDCounter = 10001; // Unique Receipt ID starts at 10001
    private static int ticketNumberCounter = 101; // Unique Ticket Number starts at 101

    public void processPayment(User user, String choice, float cost, Bank bank, Seat seat) {
        // Validate choice
        if (!choice.equals("D") && !choice.equals("C") && !choice.equals("AC")) {
            throw new IllegalArgumentException("Invalid payment choice. Use 'D', 'C', or 'AC'.");
        }

        // Retrieve the correct payment method based on choice
        PaymentOption paymentMethod = null;
        if (choice.equals("D") && user instanceof RegisteredUser) {
            paymentMethod = ((RegisteredUser) user).getDebitCard();
        } else if (choice.equals("C") && user instanceof RegisteredUser) {
            paymentMethod = ((RegisteredUser) user).getCreditCard();
        } else if (choice.equals("AC")) {
            if (user.getAcmeCredits().isEmpty() || !processAcmeCredits(user, cost)) {
                System.out.println("Insufficient AcmeCredits.");
                return;
            }
        }

        // For Debit or Credit, ensure valid payment method is retrieved
        if ((choice.equals("D") || choice.equals("C")) && paymentMethod == null) {
            System.out.println("Payment method not available for the user.");
            return;
        }

        // Process Payment (skip balance checks for simplicity)
        if (!choice.equals("AC")) {
            System.out.println("Processing payment via " + (choice.equals("D") ? "Debit" : "Credit") + " Card...");
        }

        // Update bank funds
        bank.addFunds(cost);

        // Create Receipt and Ticket
        Receipt receipt = createReceipt(cost);
        Ticket ticket = createTicket(seat);

        // Add Receipt to Bank Payment History
        bank.addReceipt(receipt);

        // Add Receipt to User's Payment History
        user.addReceipt(receipt);

        // Output success message
        System.out.println("Payment successful. Receipt and Ticket created!");
        System.out.println("Receipt ID: " + receipt.getReceiptID());
        System.out.println("Ticket Number: " + ticket.getTicketNumber() + " (Row: " + seat.getRow() + ", Column: " + seat.getColumn() + ")");
    }

    // Process AcmeCredits for payment
    private boolean processAcmeCredits(User user, float cost) {
        float totalCredits = 0;
        for (AcmeCredit credit : user.getAcmeCredits()) {
            totalCredits += credit.getCredits();
        }

        if (totalCredits >= cost) {
            float remainingCost = cost;
            List<AcmeCredit> credits = user.getAcmeCredits();

            // Deduct credits from the oldest first
            for (int i = 0; i < credits.size() && remainingCost > 0; i++) {
                AcmeCredit credit = credits.get(i);
                if (credit.getCredits() <= remainingCost) {
                    remainingCost -= credit.getCredits();
                    credits.remove(i);
                    i--;
                } else {
                    credit.setCredits(credit.getCredits() - remainingCost);
                    remainingCost = 0;
                }
            }
            return true;
        }
        return false; // Not enough credits
    }

    // Create a Receipt
    private Receipt createReceipt(float cost) {
        int receiptID = receiptIDCounter++;
        Date purchaseDate = new Date();
        return new Receipt(receiptID, purchaseDate, cost);
    }

    // Create a Ticket
    private Ticket createTicket(Seat seat) {
        int ticketNumber = ticketNumberCounter++;
        return new Ticket(ticketNumber, seat.getRow(), seat.getColumn());
    }
}
