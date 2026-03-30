import javax.swing.*;

public class MenuDemo {
    public static void main(String[] args) {
        JFrame f = new JFrame("Menu");

        JMenuBar mb = new JMenuBar();

        JMenu file = new JMenu("File");
        JMenu edit = new JMenu("Edit");

        file.add(new JMenuItem("New"));
        file.add(new JMenuItem("Open"));
        file.add(new JMenuItem("Exit"));

        edit.add(new JMenuItem("Cut"));
        edit.add(new JMenuItem("Copy"));
        edit.add(new JMenuItem("Paste"));

        mb.add(file);
        mb.add(edit);

        f.setJMenuBar(mb);
        f.setSize(300, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
