package swing;

import javax.swing.*;

public class JComboBoxDemo {
    public static void main(String[] args) {
        // Create Frame
        JFrame f = new JFrame("JComboBox Example");

        // Create Panel
        JPanel panel = new JPanel();

        // Create JComboBox with city options
        String[] cityArr = {"Rajkot", "Surat", "Baroda"};
        JComboBox  cb = new JComboBox (cityArr);

        // Add JComboBox to panel
        panel.add(cb);

        // Add panel to frame
        f.add(panel);

        // Frame settings
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(300, 150);
        f.setVisible(true);
    }
}