import javax.swing.*;
import java.awt.event.*;

public class AddNumbers {
    public static void main(String[] args) {
        JFrame f = new JFrame("Addition");

        JTextField t1 = new JTextField(5);
        JTextField t2 = new JTextField(5);
        JTextField t3 = new JTextField(5);
        t3.setEditable(false);

        JButton b = new JButton("Add");

        b.addActionListener(e -> {
            int sum = Integer.parseInt(t1.getText()) + Integer.parseInt(t2.getText());
            t3.setText("" + sum);
        });

        f.setLayout(new java.awt.FlowLayout());
        f.add(new JLabel("A:")); f.add(t1);
        f.add(new JLabel("B:")); f.add(t2);
        f.add(b);
        f.add(new JLabel("Result:")); f.add(t3);

        f.setSize(250,150);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
