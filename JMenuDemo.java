package swing;

import javax.swing.*;

public class JMenuDemo {
    public static void main(String[] args) {
        // Create Frame
        JFrame f = new JFrame("JMenu Example");

        // Create Panel
        JPanel panel = new JPanel();

        // Create MenuBar
        JMenuBar mb = new JMenuBar();

        // Create Menus
        JMenu jm = new JMenu("FILE");
        JMenu jm1 = new JMenu("EDIT");

        // Create MenuItems
        JMenuItem mi = new JMenuItem("New File");
        JMenuItem mi1 = new JMenuItem("Open File");
        JMenuItem mi2 = new JMenuItem("Save");

        // Add MenuItems into FILE menu
        jm.add(mi);
        jm.add(mi1);
        jm.add(mi2);

        // Add Menus into MenuBar
        mb.add(jm);
        mb.add(jm1);

        // Attach MenuBar to frame (recommended over panel.add(mb))
        f.setJMenuBar(mb);

        // Add panel to frame
        f.add(panel);

        // Frame settings
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(300, 150);
        f.setVisible(true);
    }
}