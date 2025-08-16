import java.util.Date;

public class Receipt {
    private int receiptID;
    private Date purchaseDate;
    private float cost;

    public Receipt(int receiptID, Date purchaseDate, float cost) {
        this.receiptID = receiptID;
        this.purchaseDate = purchaseDate;
        this.cost = cost;
    }

    public int getReceiptID() {
        return receiptID;
    }

    public Date getPurchaseDate() {
        return purchaseDate;
    }

    public float getCost() {
        return cost;
    }
}
