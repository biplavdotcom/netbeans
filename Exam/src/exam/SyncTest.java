/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exam;

// Table.java
class Table {
    synchronized void printTable(int n) {
        System.out.println("\nTable of " + n);
        for (int i = 1; i <= 10; i++) {
            System.out.print(i * n + "\t");
            try {
                Thread.sleep(100);  // Simulate delay
            } catch (Exception e) {
                System.out.println(e);
            }
        }
        System.out.println();  // Newline after table
    }
}

// MyThread.java
class MyTask extends Thread {
    Table t;
    int n;

    MyTask(Table t, int n) {
        this.t = t;
        this.n = n;
    }

    public void run() {
        t.printTable(n);
    }
}

// SynTest.java
public class SyncTest {
    public static void main(String[] args) {
        Table t = new Table();  // Shared resource

        MyTask x = new MyTask(t, 4);
        MyTask y = new MyTask(t, 5);
        MyTask z = new MyTask(t, 9);

        x.start();
        y.start();
        z.start();
    }
}
