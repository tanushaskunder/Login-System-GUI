import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class LoginGUI {

    static HashMap<String, String> users = new HashMap<>();

    public static void main(String[] args) {

        JFrame frame = new JFrame("Login System");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JLabel title = new JLabel("Login System");
        title.setBounds(140, 20, 150, 30);
        frame.add(title);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 80, 100, 25);
        frame.add(userLabel);

        JTextField userField = new JTextField();
        userField.setBounds(150, 80, 150, 25);
        frame.add(userField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 120, 100, 25);
        frame.add(passLabel);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(150, 120, 150, 25);
        frame.add(passField);

        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(50, 180, 100, 30);
        frame.add(registerBtn);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(200, 180, 100, 30);
        frame.add(loginBtn);

        // Register Action
        registerBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = userField.getText();
                String password = new String(passField.getPassword());

                if (users.containsKey(username)) {
                    JOptionPane.showMessageDialog(frame, "Username already exists!");
                } else {
                    users.put(username, password);
                    JOptionPane.showMessageDialog(frame, "Registration successful!");
                }
            }
        });

        // Login Action
        loginBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = userField.getText();
                String password = new String(passField.getPassword());

                if (users.containsKey(username) && users.get(username).equals(password)) {
                    JOptionPane.showMessageDialog(frame, "Login successful!");
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid username or password!");
                }
            }
        });

        frame.setVisible(true);
    }
}