import javax.swing.*;
import java.awt.*;

public class GraphicsDemo extends JFrame {

    public GraphicsDemo() {
        setTitle("Graphics Program - Prithvi Narayan Campus");
        setSize(400, 400);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void paint(Graphics g) {
        super.paint(g);

        // College Name
        g.drawString("Prithvi Narayan Campus", 120, 60);

        // Line
        g.drawLine(50, 100, 200, 100);

        // Rectangle
        g.drawRect(50, 120, 100, 60);

        // Circle (Oval with equal width & height)
        g.drawOval(200, 120, 80, 80);

        // Ellipse
        g.drawOval(50, 200, 150, 80);
    }

    public static void main(String[] args) {
        new GraphicsDemo();
    }
}
