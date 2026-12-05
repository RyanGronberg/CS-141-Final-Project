// Represents a stationary piece of food that creatures can eat.
public class Food extends Entity {

    // Creates a new Food item at the given location.
    public Food(Location location) {
        super(location);
    }

    // Food does not move or take action during a turn.
    public void act(World world) {
        // Intentionally does nothing.
    }

    // Returns 'F' to represent food in the console printout.
    public char getSymbol() {
        return 'F';
    }

    // Returns true because creatures can eat food.
    public boolean isEdible() {
        return true;
    }
}
