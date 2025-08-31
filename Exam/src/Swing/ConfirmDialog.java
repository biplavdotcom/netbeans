import javax.swing.*;

public class ConfirmDialog {
    public static void main(String[] args) {
        int result = JOptionPane.showConfirmDialog(null, "Do you want to continue?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (result == JOptionPane.YES_OPTION) {
            System.out.println("User selected YES");
        } else {
            System.out.println("User selected NO");
        }
    }
}
