package ui;

import service.AuthService;
import model.User;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleCombo;

    public LoginFrame() {
        setTitle("Login");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2));

        add(new JLabel("Username:"));
        usernameField = new JTextField();
        add(usernameField);

        add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        add(passwordField);

        add(new JLabel("Role:"));
        roleCombo = new JComboBox<>(new String[]{"admin", "student"});
        add(roleCombo);

        JButton loginButton = new JButton("Login");
        loginButton.addActionListener(new LoginListener());
        add(loginButton);

        setVisible(true);
    }

    private class LoginListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            String role = (String) roleCombo.getSelectedItem();

            AuthService authService = new AuthService();
            User user = authService.authenticate(username, password, role);
            if (user != null) {
                dispose();
                if (role.equals("admin")) {
                    new AdminDashboard();
                } else {
                    new StudentDashboard(user);
                }
            } else {
                JOptionPane.showMessageDialog(null, "Invalid credentials!");
            }
        }
    }
}