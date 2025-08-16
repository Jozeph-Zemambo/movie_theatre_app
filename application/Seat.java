public class Seat {
    private int row;         // Row number
    private int column;      // Column number
    private boolean available; // Availability of the seat (true = available, false = reserved)

    // Constructor
    public Seat(int row, int column) {
        this.row = row;
        this.column = column;
        this.available = true; // Default is available
    }

    // Reserve the seat
    public boolean reserveSeat() {
        if (available) {
            available = false;
            return true;
        }
        return false;
    }

    // Cancel the reservation
    public boolean cancelReservation() {
        if (!available) {
            available = true;
            return true;
        }
        return false;
    }

    // Getters and Setters
    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
