
package lab_4;
import javax.swing.*;
import javax.swing.event.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.tree.DefaultMutableTreeNode;
import java.awt.*;

public class q8 extends JFrame {
    private JSlider slider;
    private JLabel lblSliderValue;
    private JList<String> list;
    private JLabel lblListValue;
    private JProgressBar progressBar;
    private JTable table;
    private JLabel lblTableSelection;

    public q8   () {
        setTitle("Swing Components Demo with JTable");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // ---------------- Slider ----------------
        slider = new JSlider(0, 100, 50);
        slider.setMajorTickSpacing(20);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
        lblSliderValue = new JLabel("Slider Value: 50");
        slider.addChangeListener(e -> {
            lblSliderValue.setText("Slider Value: " + slider.getValue());
            progressBar.setValue(slider.getValue()); // update progress bar
        });
        add(slider);
        add(lblSliderValue);

        // ---------------- List ----------------
        String[] fruits = {"Apple", "Banana", "Mango", "Orange", "Grapes"};
        list = new JList<>(fruits);
        list.setVisibleRowCount(3);
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        lblListValue = new JLabel("Selected: None");
        list.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                lblListValue.setText("Selected: " + list.getSelectedValue());
            }
        });
        JScrollPane listScroll = new JScrollPane(list);
        listScroll.setPreferredSize(new Dimension(100, 60));
        add(listScroll);
        add(lblListValue);

        // ---------------- Table ----------------
        String[] columns = {"ID", "Name", "Age"};
        Object[][] data = {
                {1, "Alice", 23},
                {2, "Bob", 30},
                {3, "Charlie", 27},
                {4, "David", 35},
        };
        DefaultTableModel tableModel = new DefaultTableModel(data, columns);
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        lblTableSelection = new JLabel("Selected Row: None");
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                int row = table.getSelectedRow();
                lblTableSelection.setText("Selected Row: " + row + " (Name: " + table.getValueAt(row, 1) + ")");
            }
        });
        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setPreferredSize(new Dimension(300, 100));
        add(tableScroll);
        add(lblTableSelection);

        // ---------------- Progress Bar ----------------
        progressBar = new JProgressBar(0, 100);
        progressBar.setValue(50);
        progressBar.setStringPainted(true);
        add(progressBar);

        // ---------------- Tree ----------------
        DefaultMutableTreeNode root = new DefaultMutableTreeNode("Fruits");
        DefaultMutableTreeNode citrus = new DefaultMutableTreeNode("Citrus");
        citrus.add(new DefaultMutableTreeNode("Orange"));
        citrus.add(new DefaultMutableTreeNode("Lemon"));
        DefaultMutableTreeNode berries = new DefaultMutableTreeNode("Berries");
        berries.add(new DefaultMutableTreeNode("Strawberry"));
        berries.add(new DefaultMutableTreeNode("Blueberry"));
        root.add(citrus);
        root.add(berries);
        JTree tree = new JTree(root);
        JScrollPane treeScroll = new JScrollPane(tree);
        treeScroll.setPreferredSize(new Dimension(150, 120));
        add(treeScroll);

        setVisible(true);
    }

    public static void main(String[] args) {
        new q8();
    }
}
