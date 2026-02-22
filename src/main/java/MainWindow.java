import javax.swing.*;
import java.awt.*;

public class MainWindow {

    private final JFrame window;

    public MainWindow() {
        window = new JFrame();
        window.setTitle("J.gg");
        window.setSize(800, 600);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLocationRelativeTo(null);

        window.setVisible(true);

        JPanel panel = new JPanel();
        panel.setBackground(Color.DARK_GRAY);

        window.add(panel, BorderLayout.CENTER);

    }

}
