public class Ticket {
    private int ticketNumber;
    private int row;
    private int column;

    public Ticket(int ticketNumber, int row, int column) {
        this.ticketNumber = ticketNumber;
        this.row = row;
        this.column = column;
    }

    public int getTicketNumber() {
        return ticketNumber;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }
}
