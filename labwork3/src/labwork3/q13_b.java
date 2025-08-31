package lab_3;

class ThreadDemo extends Thread {
    ThreadDemo(String name) {
        super(name);
    }

    @Override
    public void run() {
        System.out.println("Thread running: " + getName());
    }
}

public class q13_b {
     public static void main(String[] args) {
         System.out.println("Lab 3 by Presis Thing");
        ThreadDemo t = new ThreadDemo("MyThreadClass");
        t.start();
    }
}
