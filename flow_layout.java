import java.awt.*;
import javax.swing.*;

/*
 * @author Shree Ganeshay Namah
 */

public class flow_layout {

    public static void main(String[] args) {

        JFrame frame = new JFrame("FlowLayout Example");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setSize(400, 200);

        frame.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 15));

        frame.add(new JButton("Button 1"));
        frame.add(new JButton("Button 2"));
        frame.add(new JButton("Long-named Button 3"));
        frame.add(new JButton("Button 4"));
        frame.add(new JButton("Button 5"));
        frame.add(new JButton("Button 6"));
        frame.add(new JButton("Button 7"));
        frame.add(new JButton("Button 8"));
        frame.add(new JButton("Button 9"));

        frame.setVisible(true);
    }
}