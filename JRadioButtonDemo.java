package swing;

import javax.swing.*;

public class JRadioButtonDemo {
    public static void main(String[] args) {
        // Create Frame
        JFrame f = new JFrame("JRadioButton Example");

        // Create Panel
        JPanel panel = new JPanel();

        // Create RadioButtons
        JRadioButton r1 = new JRadioButton("Male");
        JRadioButton r2 = new JRadioButton("Female");

        // Group radio buttons so only one can be selected at a time
        ButtonGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);

        // Add RadioButtons to panel
        panel.add(r1);
        panel.add(r2);

        // Add panel to frame
        f.add(panel);

        // Frame settings
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(300, 150);
        f.setVisible(true);
    }
}