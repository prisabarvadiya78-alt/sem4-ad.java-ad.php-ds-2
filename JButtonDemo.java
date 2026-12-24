import javax.swing.*;
public class JButtonDemo
{
    public static void main(String[] args)
    {
        JFrame f=new JFrame("JButton Example");
        JPanel panel=new JPanel();
        JButton btn=new JButton("click me");
        panel.add(btn);
        f.add(panel);
        f.setSize(300,150);
        f.setVisible(true);

    }
}
