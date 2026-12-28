package swing;

import javax.swing.*;

/**
 * @author bca
 */
public class JScrollBarDemo {
    public static void main(String[] args) {
        // Create a frame
        JFrame f = new JFrame("Scrollbar Example");

        // Create a scrollbar (by default it is vertical)
        JScrollBar s1 = new JScrollBar();
        // Set the position
        s1.setBounds(200, 10, 40, 175);
        f.add(s1);

        // Create a horizontal scrollbar
        JScrollBar s2 = new JScrollBar(JScrollBar.HORIZONTAL);
        // Set the position
        s2.setBounds(10, 150, 175, 40);
        f.add(s2);

        // Set the properties of the frame
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(300, 300);
        f.setLayout(null);
        f.setVisible(true);
    }
}