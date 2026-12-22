import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws Exception {
      Runnable task1 = ()-> {
        System.out.println("Runnable task");

      };
      Callable<Integer> task2 = ()-> {
        System.out.println("Callable task");
        return 100 + 200;
      };

      ExecutorService executor = Executors.newSingleThreadExecutor();
      executor.submit(task1);
      Future<Integer> result = executor.submit(task2);
      System.out.println(result.get());

    }
}