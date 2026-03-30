import javax.swing.*;
import java.awt.*;

public class LayoutDemo {
    public static void main(String[] args) {
        // FlowLayout Frame
        JFrame f1 = new JFrame("FlowLayout Demo");
        f1.setLayout(new FlowLayout());
        for (int i = 1; i <= 5; i++) {
            f1.add(new JButton("Button " + i));
        }
        f1.setSize(300, 200);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f1.setVisible(true);

        // GridLayout Frame
        JFrame f2 = new JFrame("GridLayout Demo");
        f2.setLayout(new GridLayout(2, 3));
        for (int i = 1; i <= 5; i++) {
            f2.add(new JButton("Button " + i));
        }
        f2.setSize(300, 200);
        f2.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f2.setVisible(true);
    }
}
