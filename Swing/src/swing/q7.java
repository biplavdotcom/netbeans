package lab_4;
import javax.swing.*;
import java.awt.event.*;

public class q7 extends JFrame implements ActionListener {
    private JMenuItem miOpen, miSave, miExit;

    public q7() {
        setTitle("Menu Demo");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ----------------- Menu Bar -----------------
        JMenuBar menuBar = new JMenuBar();

        // ----------------- File Menu -----------------
        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic(KeyEvent.VK_F); // Mnemonic: Alt+F

        // Menu items with icon, accelerator, action
        miOpen = new JMenuItem("Open", new ImageIcon("open.png"));
        miOpen.setMnemonic(KeyEvent.VK_O); // Alt+O
        miOpen.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, ActionEvent.CTRL_MASK));
        miOpen.addActionListener(this);

        miSave = new JMenuItem("Save", new ImageIcon("save.png"));
        miSave.setMnemonic(KeyEvent.VK_S); // Alt+S
        miSave.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.CTRL_MASK));

        miExit = new JMenuItem("Exit");
        miExit.setMnemonic(KeyEvent.VK_X); // Alt+X
        miExit.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, ActionEvent.CTRL_MASK));

        fileMenu.add(miOpen);
        fileMenu.add(miSave);
        fileMenu.addSeparator();
        fileMenu.add(miExit);

        menuBar.add(fileMenu);

        // ----------------- Edit Menu with Radio & Check items -----------------
        JMenu editMenu = new JMenu("Edit");
        editMenu.setMnemonic(KeyEvent.VK_E); // Alt+E

        // Radio button menu items
        JRadioButtonMenuItem rb1 = new JRadioButtonMenuItem("Option 1");
        JRadioButtonMenuItem rb2 = new JRadioButtonMenuItem("Option 2");
        ButtonGroup group = new ButtonGroup();
        group.add(rb1);
        group.add(rb2);
        rb1.setSelected(true);

        // Check box menu items
        JCheckBoxMenuItem cb1 = new JCheckBoxMenuItem("Check 1");
        JCheckBoxMenuItem cb2 = new JCheckBoxMenuItem("Check 2");
        cb2.setSelected(true);

        editMenu.add(rb1);
        editMenu.add(rb2);
        editMenu.addSeparator();
        editMenu.add(cb1);
        editMenu.add(cb2);

        menuBar.add(editMenu);

        // ----------------- Help Menu with Submenu -----------------
        JMenu helpMenu = new JMenu("Help");
        helpMenu.setMnemonic(KeyEvent.VK_H); // Alt+H

        JMenu aboutSubMenu = new JMenu("About");
        JMenuItem miVersion = new JMenuItem("Version");
        JMenuItem miAuthor = new JMenuItem("Author");

        aboutSubMenu.add(miVersion);
        aboutSubMenu.add(miAuthor);

        helpMenu.add(aboutSubMenu);

        menuBar.add(helpMenu);

        setJMenuBar(menuBar);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Action event for "Open" menu item
        if (e.getSource() == miOpen) {
            JOptionPane.showMessageDialog(this, "Open menu item clicked!");
            // Disable Save menu item as an example
            miSave.setEnabled(false);
        }
    }

    public static void main(String[] args) {
        new q7();
    }
}
