package swing;

import javax.swing.*;

public class JListDemo {
    public static void main(String[] args) {
        // Create Frame
        JFrame f = new JFrame("JList Example");

        // Create Panel
        JPanel panel = new JPanel();

        // Create JList with course options
        String[] course = {"Java", "PHP", "Python"};
        JList lt = new JList (course);

        // Add JList to panel
        panel.add(lt);

        // Add panel to frame
        f.add(panel);

        // Frame settings
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(300, 150);
        f.setVisible(true);
    }
}