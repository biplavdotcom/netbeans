import javax.swing.*;
import java.awt.*;

public class MenuExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Menu Example");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JMenuBar menuBar = new JMenuBar();

        // File menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem openItem = new JMenuItem("Open");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem exitItem = new JMenuItem("Exit");

        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();  // Separator line
        fileMenu.add(exitItem);

        // Format menu with CheckBox items
        JMenu formatMenu = new JMenu("Format");
        JCheckBoxMenuItem boldItem = new JCheckBoxMenuItem("Bold");
        JCheckBoxMenuItem italicItem = new JCheckBoxMenuItem("Italic");

        formatMenu.add(boldItem);
        formatMenu.add(italicItem);

        // View menu with RadioButton items (mutually exclusive)
        JMenu viewMenu = new JMenu("View");
        JRadioButtonMenuItem lightTheme = new JRadioButtonMenuItem("Light Theme");
        JRadioButtonMenuItem darkTheme = new JRadioButtonMenuItem("Dark Theme");

        // Group the radio buttons
        ButtonGroup themeGroup = new ButtonGroup();
        themeGroup.add(lightTheme);
        themeGroup.add(darkTheme);

        viewMenu.add(lightTheme);
        viewMenu.add(darkTheme);

        // Add menus to the menu bar
        menuBar.add(fileMenu);
        menuBar.add(formatMenu);
        menuBar.add(viewMenu);

        // Set the menu bar for the frame
        frame.setJMenuBar(menuBar);
        frame.setVisible(true);
    }
}
