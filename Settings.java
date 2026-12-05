// Holds all tunable numbers for the simulation in one place.
public class Settings {

    // Number of columns across the grid.
    public static int GRID_WIDTH = 20;

    // Number of rows down the grid.
    public static int GRID_HEIGHT = 15;

    // How many creatures spawn when the world starts or resets.
    public static int INITIAL_CREATURES = 8;

    // How many food items spawn when the world starts or resets.
    public static int INITIAL_FOOD = 20;

    // How many turns a creature can go without eating before it starves.
    public static int STARVE_TURNS = 8;

    // Whole-number percentage chance (0 to 100) for food to appear in an empty cell each turn.
    public static int FOOD_RESPAWN_CHANCE = 1;

    // Delay between turns in milliseconds when playing (smaller number = faster animation).
    public static int TURN_DELAY_MS = 125;
}
