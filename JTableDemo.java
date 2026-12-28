package swing;

import javax.swing.*;

public class JTableDemo {
    public static void main(String[] args) {
        // Create Frame
        JFrame f = new JFrame("JTable Example");

        // Column Names
        String[] columnNames = {"Name", "Roll Number", "Department"};

        // Data to be displayed in the JTable
        String[][] data = {
                {"Mahek", "4031", "CSE"},
                {"Drashti", "4014", "IT"}
        };

        // Create the JTable
        JTable table = new JTable(data, columnNames);

        // Add table to scroll pane
        JScrollPane sp = new JScrollPane(table);

        // Add scroll pane to frame
        f.add(sp);

        // Frame settings
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(300, 150);
        f.setVisible(true);
    }
}