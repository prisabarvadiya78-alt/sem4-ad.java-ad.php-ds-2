package swing;

import javax.swing.*;

public class JCheckboxDemo
{
    public static void main(String[] args)
    {
        // Create Frame
        JFrame f = new JFrame("JCheckBox Example");

        // Create Panel
        JPanel panel = new JPanel();

        // Create checkboxes
        JCheckBox checkbox = new JCheckBox("Java");
        JCheckBox checkbox1 = new JCheckBox("PHP");

        // Add checkboxes to panel
        panel.add(checkbox);
        panel.add(checkbox1);

        // Add panel to frame
        f.add(panel);

        // Frame settings
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(300, 150);
        f.setVisible(true);
    }
}