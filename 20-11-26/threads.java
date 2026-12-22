import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {


      // System.out.println("Task1");
      // Thread.sleep(2000);
      // System.out.println("Task2");
      // Thread.sleep(2000);
      // System.out.println("Task3");
    // System.out.println("Task1");
    // Thread t= Thread.currentThread();
    // System.out.println(t);

    // System.out.println(t.getPriority());
    // System.out.println(t.isAlive());

    // Thread t1 = new Thread(()-> {
    //   System.out.println("Thread 1 is running");
    // });

    //  Thread t2 = new Thread(()-> {
    //   System.out.println("Thread 2 is running");
    // });

    // t2.setPriority(8);
    // t1.setPriority(1);

    // System.out.println(t1.getPriority());
    // System.out.println(t2.getPriority());

    // t1.start();
    // t2.start();

  Thread t1 = new Thread(()-> {
  System.out.println("Placing the Order");
  });

  Thread t2 = new Thread(()-> {
  System.out.println("Confirm the order");
  });

  Thread t3 = new Thread(()-> {
  System.out.println("Ready to pick");
  });

  // t1.setPriority(2);
  // t2.setPriority(5);
  // t3.setPriority(9);
  // System.out.println(t1.getPriority());
  // System.out.println(t2.getPriority());
  // System.out.println(t3.getPriority());

  t1.start();
  t2.start();
  t3.start();

  t1.join();
  t2.join();
  t3.join();

  System.out.println("Ready to eat the food");



    }
}