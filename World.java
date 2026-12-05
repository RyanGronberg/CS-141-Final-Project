import java.util.ArrayList;

// Stores the 2D grid of entities and runs the simulation rules each turn.
public class World {

    private int rows;
    private int cols;
    private Entity[][] grid;
    private ArrayList<Entity> entities;
    private int turnCount;

    // Creates a new World using the dimensions and counts defined in Settings.
    public World() {
        this.rows = Settings.GRID_HEIGHT;
        this.cols = Settings.GRID_WIDTH;
        this.reset();
    }

    // Clears the grid and spawns the starting creatures and food.
    public void reset() {
        this.grid = new Entity[this.rows][this.cols];
        this.entities = new ArrayList<Entity>();
        this.turnCount = 0;

        this.spawnInitialFood(Settings.INITIAL_FOOD);
        this.spawnInitialCreatures(Settings.INITIAL_CREATURES);
    }

    // Returns the number of rows in the grid.
    public int getRows() {
        return this.rows;
    }

    // Returns the number of columns in the grid.
    public int getCols() {
        return this.cols;
    }

    // Returns the current turn number.
    public int getTurnCount() {
        return this.turnCount;
    }

    // Checks whether a Location is within the grid boundaries.
    public boolean isInside(Location loc) {
        if (loc == null) {
            return false;
        }
        int r = loc.getRow();
        int c = loc.getCol();
        return r >= 0 && r < this.rows && c >= 0 && c < this.cols;
    }

    // Returns the Entity at the given Location, or null if empty or out of bounds.
    public Entity getEntityAt(Location loc) {
        if (!this.isInside(loc)) {
            return null;
        }
        return this.grid[loc.getRow()][loc.getCol()];
    }

    // Returns the Entity at the given row and column, or null if empty.
    public Entity getEntityAt(int row, int col) {
        if (row < 0 || row >= this.rows || col < 0 || col >= this.cols) {
            return null;
        }
        return this.grid[row][col];
    }

    // Places a new Entity into the grid and active list if its cell is valid and empty.
    public boolean addEntity(Entity entity) {
        if (entity == null) {
            return false;
        }
        Location loc = entity.getLocation();
        if (!this.isInside(loc)) {
            return false;
        }
        if (this.getEntityAt(loc) != null) {
            return false;
        }
        this.grid[loc.getRow()][loc.getCol()] = entity;
        this.entities.add(entity);
        return true;
    }

    // Moves an existing Entity from its current cell to an empty destination cell.
    public void moveEntity(Entity entity, Location destination) {
        if (entity == null || destination == null) {
            return;
        }
        if (!this.isInside(destination)) {
            return;
        }
        if (this.getEntityAt(destination) != null) {
            return;
        }
        Location oldLoc = entity.getLocation();
        this.grid[oldLoc.getRow()][oldLoc.getCol()] = null;
        this.grid[destination.getRow()][destination.getCol()] = entity;
        entity.setLocation(destination);
    }

    // Removes an Entity from the grid, marks it dead, and removes it from the list.
    public void removeEntity(Entity entity) {
        if (entity == null) {
            return;
        }
        Location loc = entity.getLocation();
        if (this.isInside(loc) && this.grid[loc.getRow()][loc.getCol()] == entity) {
            this.grid[loc.getRow()][loc.getCol()] = null;
        }
        entity.die();
        for (int i = 0; i < this.entities.size(); i++) {
            if (this.entities.get(i) == entity) {
                this.entities.remove(i);
                break;
            }
        }
    }

    // Finds the Location of the closest edible entity to the given origin, or null if none exist.
    public Location findNearestEdible(Location origin) {
        if (origin == null) {
            return null;
        }
        Location nearest = null;
        int shortestDistance = Integer.MAX_VALUE;

        for (int r = 0; r < this.rows; r++) {
            for (int c = 0; c < this.cols; c++) {
                Entity current = this.grid[r][c];
                if (current != null && current.isEdible()) {
                    Location candidate = current.getLocation();
                    int distance = origin.distanceTo(candidate);
                    if (distance < shortestDistance) {
                        shortestDistance = distance;
                        nearest = candidate;
                    }
                }
            }
        }
        return nearest;
    }

    // Advances the simulation by one turn: entities act, then new food may respawn.
    public void step() {
        this.turnCount = this.turnCount + 1;

        // Copy current entities into a fixed array so removals during the turn do not skip agents.
        Entity[] turnOrder = new Entity[this.entities.size()];
        for (int i = 0; i < this.entities.size(); i++) {
            turnOrder[i] = this.entities.get(i);
        }

        for (int i = 0; i < turnOrder.length; i++) {
            Entity current = turnOrder[i];
            if (current != null && current.isAlive()) {
                current.act(this);
            }
        }

        this.respawnFood();
    }

    // Checks every empty cell and spawns new food based on the respawn percentage setting.
    private void respawnFood() {
        for (int r = 0; r < this.rows; r++) {
            for (int c = 0; c < this.cols; c++) {
                if (this.grid[r][c] == null) {
                    if (RandomFactory.chancePercent(Settings.FOOD_RESPAWN_CHANCE)) {
                        Location loc = new Location(r, c);
                        this.addEntity(new Food(loc));
                    }
                }
            }
        }
    }

    // Spawns the requested number of Food entities in random empty cells.
    private void spawnInitialFood(int count) {
        int placed = 0;
        int attempts = 0;
        int maxAttempts = this.rows * this.cols * 10;

        while (placed < count && attempts < maxAttempts) {
            attempts = attempts + 1;
            Location loc = RandomFactory.createRandomLocation(this.rows, this.cols);
            if (this.getEntityAt(loc) == null) {
                this.addEntity(new Food(loc));
                placed = placed + 1;
            }
        }
    }

    // Spawns the requested number of Creature entities in random empty cells.
    private void spawnInitialCreatures(int count) {
        int placed = 0;
        int attempts = 0;
        int maxAttempts = this.rows * this.cols * 10;

        while (placed < count && attempts < maxAttempts) {
            attempts = attempts + 1;
            Location loc = RandomFactory.createRandomLocation(this.rows, this.cols);
            if (this.getEntityAt(loc) == null) {
                this.addEntity(new Creature(loc));
                placed = placed + 1;
            }
        }
    }

    // Builds a multi-line text picture of the current grid for console testing.
    public String toGridString() {
        String result = "Turn " + this.turnCount + "\n";
        for (int r = 0; r < this.rows; r++) {
            for (int c = 0; c < this.cols; c++) {
                Entity entity = this.grid[r][c];
                if (entity == null) {
                    result = result + ". ";
                } else {
                    result = result + entity.getSymbol() + " ";
                }
            }
            result = result + "\n";
        }
        return result;
    }
}
