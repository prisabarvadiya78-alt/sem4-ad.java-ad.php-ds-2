package swing;

import javax.swing.*;

public class JTextFieldDemo {
    public static void main(String[] args) {
        // Create Frame
        JFrame f = new JFrame("JTextField Example");

        // Create Panel
        JPanel panel = new JPanel();

        // Create JTextField and JPasswordField
        JTextField jtf = new JTextField(20);
        JPasswordField pass = new JPasswordField(20);

        // Add fields to panel
        panel.add(jtf);
        panel.add(pass);

        // Add panel to frame
        f.add(panel);

        // Frame settings
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(300, 150);
        f.setVisible(true);
    }
}