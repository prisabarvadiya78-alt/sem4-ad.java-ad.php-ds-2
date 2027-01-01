import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RegistrationForm extends JFrame implements ActionListener
{

    JLabel l1, l2, l3, l4, l5, l6;
    JTextField t1, t2;
    JPasswordField t3;
    JRadioButton r1, r2, r3;
    ButtonGroup bg;
    JComboBox<String> cb;
    JTextArea ta;
    JButton b1, b2;

    RegistrationForm() {

        setTitle("Student Registration Form");
        setSize(450, 500);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        l1 = new JLabel("Student Name:");
        l1.setBounds(50, 40, 120, 25);
        add(l1);

        t1 = new JTextField();
        t1.setBounds(180, 40, 180, 25);
        add(t1);

        l2 = new JLabel("Email:");
        l2.setBounds(50, 80, 120, 25);
        add(l2);

        t2 = new JTextField();
        t2.setBounds(180, 80, 180, 25);
        add(t2);

        l3 = new JLabel("Password:");
        l3.setBounds(50, 120, 120, 25);
        add(l3);

        t3 = new JPasswordField();
        t3.setBounds(180, 120, 180, 25);
        add(t3);

        l4 = new JLabel("Gender:");
        l4.setBounds(50, 160, 120, 25);
        add(l4);

        r1 = new JRadioButton("Male");
        r2 = new JRadioButton("Female");
        r3 = new JRadioButton("Other");

        r1.setBounds(180, 160, 60, 25);
        r2.setBounds(240, 160, 80, 25);
        r3.setBounds(320, 160, 70, 25);

        bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);
        bg.add(r3);

        add(r1);
        add(r2);
        add(r3);

        l5 = new JLabel("Course:");
        l5.setBounds(50, 200, 120, 25);
        add(l5);

        String courses[] = {
                "Select Course", "BCA", "B.Sc IT",
                "MCA", "B.Tech"
        };

        cb = new JComboBox<>(courses);
        cb.setBounds(180, 200, 180, 25);
        add(cb);

        l6 = new JLabel("Address:");
        l6.setBounds(50, 240, 120, 25);
        add(l6);

        ta = new JTextArea();
        JScrollPane sp = new JScrollPane(ta);
        sp.setBounds(180, 240, 180, 60);
        add(sp);

        b1 = new JButton("Register");
        b1.setBounds(100, 340, 100, 30);
        add(b1);

        b2 = new JButton("Reset");
        b2.setBounds(220, 340, 100, 30);
        add(b2);

        b1.addActionListener(this);
        b2.addActionListener(this);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == b1) {

            String name = t1.getText();
            String email = t2.getText();
            String password = new String(t3.getPassword());
            String gender = "";

            if (r1.isSelected())
                gender = "Male";
            else if (r2.isSelected())
                gender = "Female";
            else if (r3.isSelected())
                gender = "Other";

            String course = cb.getSelectedItem().toString();
            String address = ta.getText();

            if (name.isEmpty() || email.isEmpty() ||
                    password.isEmpty() || gender.isEmpty() ||
                    cb.getSelectedIndex() == 0) {

                JOptionPane.showMessageDialog(
                        this, "Please fill all required fields!"
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Registration Successful!\n" +
                                "Name: " + name + "\n" +
                                "Email: " + email + "\n" +
                                "Gender: " + gender + "\n" +
                                "Course: " + course + "\n" +
                                "Address: " + address
                );
            }

        } else if (e.getSource() == b2) {

            t1.setText("");
            t2.setText("");
            t3.setText("");
            bg.clearSelection();
            cb.setSelectedIndex(0);
            ta.setText("");
        }
    }

    public static void main(String[] args) {
        new RegistrationForm();
    }
}
