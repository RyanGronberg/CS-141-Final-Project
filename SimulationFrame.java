import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

// Main graphical window containing the grid view and Play/Pause and Reset buttons.
public class SimulationFrame extends JFrame {

    private World world;
    private WorldPanel worldPanel;
    private Timer timer;
    private JButton playPauseButton;
    private JButton resetButton;

    // Sets up the window, simulation timer, and control buttons.
    public SimulationFrame() {
        this.world = new World();
        this.worldPanel = new WorldPanel(this.world);

        this.setTitle("Multi-Agent Simulation");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());
        this.add(this.worldPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        this.playPauseButton = new JButton("Play");
        this.resetButton = new JButton("Reset");
        buttonPanel.add(this.playPauseButton);
        buttonPanel.add(this.resetButton);
        this.add(buttonPanel, BorderLayout.SOUTH);

        this.timer = new Timer(Settings.TURN_DELAY_MS, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                world.step();
                worldPanel.repaint();
            }
        });

        this.playPauseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                togglePlayPause();
            }
        });

        this.resetButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                resetSimulation();
            }
        });

        this.pack();
        this.setLocationRelativeTo(null);
    }

    // Starts or pauses the simulation timer and updates the button label.
    private void togglePlayPause() {
        if (this.timer.isRunning()) {
            this.timer.stop();
            this.playPauseButton.setText("Play");
        } else {
            this.timer.start();
            this.playPauseButton.setText("Pause");
        }
    }

    // Stops the timer, resets the world to its initial state, and redraws the grid.
    private void resetSimulation() {
        this.timer.stop();
        this.playPauseButton.setText("Play");
        this.world.reset();
        this.worldPanel.repaint();
    }

    // Entry point for launching the graphical simulation window.
    public static void main(String[] args) {
        SimulationFrame frame = new SimulationFrame();
        frame.setVisible(true);
    }
}
