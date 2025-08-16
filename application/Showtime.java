import java.util.Random;

public class Showtime {
    private DateTime showDateTime; // Date and time of the show
    private Seat[][] seats; // 2D array of Seat objects
    private int rows; // Number of rows in the seat layout
    private int columns; // Number of columns in the seat layout(USE ASCII VALUES FOR LETTERS- EASIER)

    // Constructor
    public Showtime(DateTime showDateTime) {
        this.showDateTime = showDateTime;

        // Randomize rows and columns within the allowed range
        Random random = new Random();
        this.rows = random.nextInt(5) + 8; // Random number between 8 and 12
        this.columns = random.nextInt(4) + 7; // Random number between 7 and 10

        this.seats = new Seat[rows][columns];
        initializeSeats();
    }

    // Initialize seats with their row and column numbers
    private void initializeSeats() {
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                seats[row][column] = new Seat(row + 1, column + 1); // Rows and columns are 1-based
            }
        }
    }

    // Reserve a seat by row and column
    public boolean reserveSeat(int row, int column) {
        if (isValidSeat(row, column)) {
            return seats[row - 1][column - 1].reserveSeat(); // Adjust for 0-based indexing
        }
        return false;
    }

    // Cancel a reservation by row and column
    public boolean cancelSeat(int row, int column) {
        if (isValidSeat(row, column)) {
            return seats[row - 1][column - 1].cancelReservation(); // Adjust for 0-based indexing
        }
        return false;
    }

    // Check if a seat is available
    public boolean isSeatAvailable(int row, int column) {
        if (isValidSeat(row, column)) {
            return seats[row - 1][column - 1].isAvailable(); // Adjust for 0-based indexing
        }
        return false;
    }

    // Validate if a seat exists within bounds
    private boolean isValidSeat(int row, int column) {
        return row > 0 && row <= rows && column > 0 && column <= columns;
    }

    // Display all seat availability
    public void displaySeats() {
        for (int row = 0; row < seats.length; row++) {
            for (int column = 0; column < seats[row].length; column++) {
                System.out.print(seats[row][column].isAvailable() ? "[A] " : "[R] ");
            }
            System.out.println();
        }
    }

    // Getters
    public DateTime getShowDateTime() {
        return showDateTime;
    }

    public Seat[][] getSeats() {
        return seats;
    }

    public int getRows() {
        return rows;
    }

    public int getColumns() {
        return columns;
    }
}
