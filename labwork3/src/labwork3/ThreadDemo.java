/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labwork3;

// Step 1: Create a subclass of Thread
class MyThread extends Thread {
    private String threadName;

    MyThread(String name) {
        threadName = name;
    }

    // Step 2: Override run() method
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(threadName + " is running, i = " + i);
            try {
                Thread.sleep(500); // Pause for 0.5 seconds
            } catch (InterruptedException e) {
                System.out.println(threadName + " interrupted.");
            }
        }
        System.out.println(threadName + " finished.");
    }
}

// Main class
public class ThreadDemo {
    public static void main(String[] args) {
        // Step 3: Create thread objects
        MyThread t1 = new MyThread("Thread-1");
        MyThread t2 = new MyThread("Thread-2");

        // Step 4: Start the threads
        t1.start();
        t2.start();

        System.out.println("Main method finished execution.");
    }
}

