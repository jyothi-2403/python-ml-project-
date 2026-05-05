import ui.LoginGUI;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Main class to launch the Vehicle Rental System application.
 */
public class Main {
    public static void main(String[] args) {
        // Set the native system look and feel for better appearance
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Failed to set Look and Feel.");
        }

        // Launch the Login GUI on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            LoginGUI loginGui = new LoginGUI();
            loginGui.setVisible(true);
        });
    }
}
