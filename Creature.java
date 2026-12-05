// Represents an autonomous creature that searches for food, eats, and can starve.
public class Creature extends Entity {

    private int turnsWithoutFood;

    // Creates a new Creature at the given location with zero hunger.
    public Creature(Location location) {
        super(location);
        this.turnsWithoutFood = 0;
    }

    // Moves toward the nearest food, eats if it lands on food, or starves if too hungry.
    public void act(World world) {
        if (world == null || !this.isAlive()) {
            return;
        }

        Location targetFood = world.findNearestEdible(this.getLocation());
        Location nextStep = this.chooseNextStep(world, targetFood);

        if (nextStep != null) {
            Entity occupant = world.getEntityAt(nextStep);
            if (occupant != null && occupant.isEdible()) {
                world.removeEntity(occupant);
                this.turnsWithoutFood = 0;
                world.moveEntity(this, nextStep);
                return;
            } else if (occupant == null) {
                world.moveEntity(this, nextStep);
            }
        }

        this.turnsWithoutFood = this.turnsWithoutFood + 1;
        if (this.turnsWithoutFood >= Settings.STARVE_TURNS) {
            world.removeEntity(this);
        }
    }

    // Picks an adjacent empty or edible cell that gets closer to the target location.
    private Location chooseNextStep(World world, Location target) {
        Location current = this.getLocation();
        int row = current.getRow();
        int col = current.getCol();

        // Check the four orthogonal neighbors: up, down, left, right.
        Location[] candidates = new Location[4];
        candidates[0] = new Location(row - 1, col);
        candidates[1] = new Location(row + 1, col);
        candidates[2] = new Location(row, col - 1);
        candidates[3] = new Location(row, col + 1);

        // If there is no food anywhere, pick a random valid open neighbor.
        if (target == null) {
            int start = RandomFactory.randomInt(4);
            for (int i = 0; i < 4; i++) {
                int index = (start + i) % 4;
                Location candidate = candidates[index];
                if (this.canStepOnto(world, candidate)) {
                    return candidate;
                }
            }
            return null;
        }

        // Otherwise, pick the valid neighbor closest to the target food.
        Location bestStep = null;
        int bestDistance = Integer.MAX_VALUE;

        for (int i = 0; i < candidates.length; i++) {
            Location candidate = candidates[i];
            if (!this.canStepOnto(world, candidate)) {
                continue;
            }
            int dist = candidate.distanceTo(target);
            if (dist < bestDistance) {
                bestDistance = dist;
                bestStep = candidate;
            }
        }
        return bestStep;
    }

    // Checks if a cell is inside the grid and either empty or holds edible food.
    private boolean canStepOnto(World world, Location loc) {
        if (!world.isInside(loc)) {
            return false;
        }
        Entity occupant = world.getEntityAt(loc);
        if (occupant == null) {
            return true;
        }
        return occupant.isEdible();
    }

    // Returns 'C' to represent a creature in the console printout.
    public char getSymbol() {
        return 'C';
    }

    // Returns false because creatures do not eat other creatures.
    public boolean isEdible() {
        return false;
    }
}
