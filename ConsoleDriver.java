// Runs the simulation in the console for 20 turns without opening a graphical window.
public class ConsoleDriver {

    // Entry point for testing the model rules via text output.
    public static void main(String[] args) {
        World world = new World();
        System.out.println(world.toGridString());

        for (int turn = 1; turn <= 20; turn++) {
            world.step();
            System.out.println(world.toGridString());
        }
    }
}
