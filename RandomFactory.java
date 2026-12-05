import java.util.Random;

// Factory class that isolates all randomness and creates random objects for the model.
public class RandomFactory {

    private static Random rng = new Random();

    // Creates and returns a random Location within the given grid dimensions.
    public static Location createRandomLocation(int rows, int cols) {
        int r = rng.nextInt(rows);
        int c = rng.nextInt(cols);
        return new Location(r, c);
    }

    // Returns a random integer from 0 (inclusive) up to max (exclusive).
    public static int randomInt(int max) {
        if (max <= 0) {
            return 0;
        }
        return rng.nextInt(max);
    }

    // Returns true with the given whole-number percentage probability (0 to 100).
    public static boolean chancePercent(int percent) {
        if (percent <= 0) {
            return false;
        }
        if (percent >= 100) {
            return true;
        }
        int roll = rng.nextInt(100);
        return roll < percent;
    }
}
