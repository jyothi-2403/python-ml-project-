package ui;

import javax.swing.*;
import java.awt.*;

/**
 * Login Interface for Vehicle Rental System
 */
public class LoginGUI extends JFrame {

    public LoginGUI() {
        setTitle("Login - Vehicle Rental System");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("System Login", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 15));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 20, 30));

        JLabel userLabel = new JLabel("Username:");
        JTextField userField = new JTextField();
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField();

        JButton loginButton = new JButton("Login");

        formPanel.add(userLabel);
        formPanel.add(userField);
        formPanel.add(passLabel);
        formPanel.add(passField);
        formPanel.add(new JLabel("")); // spacer
        formPanel.add(loginButton);

        add(formPanel, BorderLayout.CENTER);

        JLabel infoLabel = new JLabel("Admin: admin/admin123 | User: user/user123", SwingConstants.CENTER);
        infoLabel.setBorder(BorderFactory.createEmptyBorder(5, 5, 10, 5));
        add(infoLabel, BorderLayout.SOUTH);

        loginButton.addActionListener(e -> {
            String username = userField.getText();
            String password = new String(passField.getPassword());

            if (username.equals("admin") && password.equals("admin123")) {
                openMainGUI(true);
            } else if (username.equals("user") && password.equals("user123")) {
                openMainGUI(false);
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Username or Password!", "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Add Enter key support
        getRootPane().setDefaultButton(loginButton);
        setLocationRelativeTo(null);
    }

    private void openMainGUI(boolean isAdmin) {
        MainGUI mainGUI = new MainGUI(isAdmin);
        mainGUI.setVisible(true);
        this.dispose(); // Close login window
    }
}
