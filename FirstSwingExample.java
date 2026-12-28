import javax.swing.*;

public class  FirstSwingExample
{
    public static void main(String[] args)
    {
        JFrame f = new JFrame();
        JButton b = new JButton("click ");
        f.add(b);
        f.setSize(400, 500); // (w) (h)
        f.setLayout(null);
        f.setVisible(true);
    }
}