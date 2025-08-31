package labwork3;

class Money {
    int rupee;
    int paisa;

    // Method to set money values
    void setMoney(int r, int p) {
        this.rupee = r;
        this.paisa = p;
    }

    // Method to display money
    void displayMoney() {
        System.out.println(rupee + " Rupee " + paisa + " Paisa");
    }

    // Method to add two Money objects and store result in this object
    void addMoney(Money m1, Money m2) {
        int totalRupee = m1.rupee + m2.rupee;
        int totalPaisa = m1.paisa + m2.paisa;

        // Convert paisa to rupee if >= 100
        totalRupee += totalPaisa / 100;
        totalPaisa = totalPaisa % 100;

        this.rupee = totalRupee;
        this.paisa = totalPaisa;
    }
}

public class MoneyTest {
    public static void main(String[] args) {
        // Create Money objects
        Money m1 = new Money();
        Money m2 = new Money();
        Money result = new Money();

        // Set values
        m1.setMoney(5, 75);
        m2.setMoney(7, 30);

        // Add m1 and m2, store in result
        result.addMoney(m1, m2);

        // Display all values
        System.out.print("First Amount: ");
        m1.displayMoney();

        System.out.print("Second Amount: ");
        m2.displayMoney();

        System.out.print("Total Amount: ");
        result.displayMoney();
    }
}


