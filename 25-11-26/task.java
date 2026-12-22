
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws Exception {

        int[] marks = {85, 90, 78, 88, 95};
        int totalSubjects = marks.length;
        int maxMarks = totalSubjects * 100;

        
        Runnable r = () -> {
            int total = 0;
            for (int m : marks) {
                total += m;
            }
            double percentage = (total * 100.0) / maxMarks;

            System.out.println("Runnable:");
            System.out.println("Total Marks: " + total);
            System.out.println("Percentage: " + percentage + "%");
        };

        Thread t = new Thread(r);
        t.start();
        t.join();

        Callable<Integer> c = () -> {
            int total = 0;
            for (int m : marks) {
                total += m;
            }
            return total;
        };

        ExecutorService es = Executors.newSingleThreadExecutor();
        Future<Integer> result = es.submit(c);

        int total = result.get();
        double percentage = (total * 100.0) / maxMarks;

        System.out.println("\nCallable:");
        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage + "%");

        es.shutdown();
    }
}
