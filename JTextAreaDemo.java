package swing;

import javax.swing.*;

public class JTextAreaDemo {
    public static void main(String[] args) {
        // Create Frame
        JFrame f = new JFrame("JTextArea Example");

        // Create Panel
        JPanel panel = new JPanel();

        // Create JTextArea (5 rows, 10 columns)
        JTextArea ta = new JTextArea(5, 10);

        // Add JTextArea to panel
        panel.add(ta);

        // Add panel to frame
        f.add(panel);

        // Frame settings
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(300, 150);
        f.setVisible(true);
    }
}