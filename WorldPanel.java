import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.JPanel;

// Swing panel that draws the current state of the World grid.
public class WorldPanel extends JPanel {

    private static final int CELL_SIZE = 28;
    private World world;

    // Creates a drawing panel linked to the given World model.
    public WorldPanel(World world) {
        this.world = world;
        int width = world.getCols() * CELL_SIZE;
        int height = world.getRows() * CELL_SIZE;
        this.setPreferredSize(new Dimension(width, height));
        this.setBackground(Color.WHITE);
    }

    // Paints the grid lines and draws colored circles for Food and Creatures.
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int rows = this.world.getRows();
        int cols = this.world.getCols();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int x = c * CELL_SIZE;
                int y = r * CELL_SIZE;

                g.setColor(Color.LIGHT_GRAY);
                g.drawRect(x, y, CELL_SIZE, CELL_SIZE);

                Entity entity = this.world.getEntityAt(r, c);
                if (entity == null) {
                    continue;
                }

                if (entity instanceof Food) {
                    g.setColor(new Color(46, 160, 67));
                    g.fillOval(x + 6, y + 6, CELL_SIZE - 12, CELL_SIZE - 12);
                } else if (entity instanceof Creature) {
                    g.setColor(new Color(30, 115, 215));
                    g.fillOval(x + 3, y + 3, CELL_SIZE - 6, CELL_SIZE - 6);
                }
            }
        }
    }
}
