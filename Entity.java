// Abstract parent class for any object that can occupy a cell in the grid.
public abstract class Entity {

    private Location location;
    private boolean alive;

    // Creates a living entity at the given starting location.
    public Entity(Location location) {
        this.location = location;
        this.alive = true;
    }

    // Returns the current grid location of this entity.
    public Location getLocation() {
        return this.location;
    }

    // Updates the stored grid location of this entity.
    public void setLocation(Location location) {
        this.location = location;
    }

    // Returns true if this entity is still active in the simulation.
    public boolean isAlive() {
        return this.alive;
    }

    // Marks this entity as dead so the world will remove it.
    public void die() {
        this.alive = false;
    }

    // Defines what this entity does during one turn of the simulation.
    public abstract void act(World world);

    // Returns a single character used to display this entity in text mode.
    public abstract char getSymbol();

    // Returns true if a creature can move onto and eat this entity.
    public abstract boolean isEdible();
}
