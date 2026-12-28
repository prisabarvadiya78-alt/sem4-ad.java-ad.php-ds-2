package swing;
import javax.swing.*;

public class JlabelDemo
{
    public static void main(String[] args)
    {
        JFrame f=new JFrame("JLabel Example");
        JLabel lbl=new JLabel("java swing Label Demo",JLabel.CENTER);
        f.add(lbl);
        f.setSize(300,150);
        f.setVisible(true);
    }
}
