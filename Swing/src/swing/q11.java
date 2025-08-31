package lab_4;
import javax.swing.*;
import java.awt.*;


public class q11 extends JFrame {
    public q11() {
        setTitle("Internal Frames Demo");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Desktop pane to hold internal frames
        JDesktopPane desktopPane = new JDesktopPane();
        getContentPane().add(desktopPane);

        // ---------------- Internal Frame 1 ----------------
        JInternalFrame internalFrame1 = new JInternalFrame(
                "Internal Frame 1", true, true, true, true);
        internalFrame1.setSize(200, 150);
        internalFrame1.setLocation(50, 50);
        internalFrame1.setVisible(true);

        // Add some content
        JLabel label1 = new JLabel("This is Frame 1");
        internalFrame1.add(label1, BorderLayout.CENTER);

        desktopPane.add(internalFrame1);

        // ---------------- Internal Frame 2 ----------------
        JInternalFrame internalFrame2 = new JInternalFrame(
                "Internal Frame 2", true, true, true, true);
        internalFrame2.setSize(200, 150);
        internalFrame2.setLocation(300, 100);
        internalFrame2.setVisible(true);

        JLabel label2 = new JLabel("This is Frame 2");
        internalFrame2.add(label2, BorderLayout.CENTER);

        desktopPane.add(internalFrame2);

        setVisible(true);
    }

    public static void main(String[] args) {
        new q11();
    }
}
