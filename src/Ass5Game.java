import game.Game;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 * Shows the title screen and launches the game when the player presses Start.
 */
public class Ass5Game {
    /**
     * Opens the title screen on the Swing event thread.
     *
     * @param args Command-line arguments (not used in this application).
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Ass5Game::showTitleScreen);
    }

    private static void showTitleScreen() {
        JFrame titleWindow = new JFrame("Arkanoid Game");
        titleWindow.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        titleWindow.setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setPreferredSize(new Dimension(Game.SCREEN_WIDTH, Game.SCREEN_HEIGHT));
        panel.setBackground(new Color(19, 25, 48));

        JLabel title = new JLabel("Arkanoid Game");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 56f));
        title.setForeground(Color.WHITE);

        JButton startButton = new JButton("Start");
        startButton.setFont(startButton.getFont().deriveFont(Font.BOLD, 20f));
        startButton.setPreferredSize(new Dimension(150, 48));
        startButton.addActionListener(event -> {
            Game game = new Game();
            for (Frame frame : Frame.getFrames()) {
                if (frame.isShowing() && "Arkanoid".equals(frame.getTitle())) {
                    frame.setLocation(titleWindow.getLocation());
                    break;
                }
            }
            titleWindow.dispose();

            new Thread(() -> {
                game.initialize();
                game.run();
            }, "arkanoid-game").start();
        });

        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = 0;
        constraints.gridy = 0;
        constraints.insets = new Insets(0, 0, 24, 0);
        panel.add(title, constraints);
        constraints.gridy = 1;
        constraints.insets = new Insets(0, 0, 0, 0);
        panel.add(startButton, constraints);

        titleWindow.setContentPane(panel);
        titleWindow.getRootPane().setDefaultButton(startButton);
        titleWindow.pack();
        titleWindow.setLocationRelativeTo(null);
        titleWindow.setVisible(true);
    }
}
