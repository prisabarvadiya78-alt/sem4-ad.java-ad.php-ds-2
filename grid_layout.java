import javax.swing.*;
import java.awt.*;
public class grid_layout
{
    public static void main(String[] args)
    {

        JFrame frame = new JFrame("GridLayout Demo");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setSize(400, 300);

        frame.setLayout(new GridLayout(4, 3));

        for (int i = 1; i <= 12; i++) {
            frame.add(new JButton("Button " + i));
        }

        frame.setVisible(true);
    }
}