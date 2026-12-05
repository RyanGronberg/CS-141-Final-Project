// Represents a specific row and column coordinate on the 2D grid.
public class Location {

    private int row;
    private int col;

    // Creates a new Location with the given row and column.
    public Location(int row, int col) {
        this.row = row;
        this.col = col;
    }

    // Returns the row index.
    public int getRow() {
        return this.row;
    }

    // Returns the column index.
    public int getCol() {
        return this.col;
    }

    // Calculates the number of non-diagonal steps (Manhattan distance) to another Location.
    public int distanceTo(Location other) {
        if (other == null) {
            return Integer.MAX_VALUE;
        }
        int rowDiff = this.row - other.getRow();
        if (rowDiff < 0) {
            rowDiff = -rowDiff;
        }
        int colDiff = this.col - other.getCol();
        if (colDiff < 0) {
            colDiff = -colDiff;
        }
        return rowDiff + colDiff;
    }

    // Checks if this Location has the exact same row and column as another Location.
    public boolean isSameAs(Location other) {
        if (other == null) {
            return false;
        }
        return this.row == other.getRow() && this.col == other.getCol();
    }
}
