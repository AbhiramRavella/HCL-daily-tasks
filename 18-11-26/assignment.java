import java.util.*;
import java.util.stream.*;

class Order {
    int orderId;
    String customerName;
    String product;
    String category;
    double amount;
    String status;
    String city;

    Order(int orderId, String customerName, String product,
          String category, double amount, String status, String city) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.product = product;
        this.category = category;
        this.amount = amount;
        this.status = status;
        this.city = city;
    }

    public String toString() {
        return "Order ID: " + orderId +
               ", Customer: " + customerName +
               ", Product: " + product +
               ", Category: " + category +
               ", Amount: " + amount +
               ", Status: " + status +
               ", City: " + city;
    }
}

public class Main {
    public static void main(String[] args) {

        List<Order> orders = Arrays.asList(
            new Order(101, "Ravi", "Laptop", "Electronics", 55000, "Delivered", "Hyderabad"),
            new Order(102, "Raj", "Phone", "Electronics", 25000, "Pending", "Vijayawada"),
            new Order(103, "Kiran", "Shoes", "Fashion", 3000, "Delivered", "Hyderabad"),
            new Order(104, "Arjun", "Watch", "Fashion", 5000, "Cancelled", "Chennai"),
            new Order(105, "Sai", "Tablet", "Electronics", 30000, "Delivered", "Chennai"),
            new Order(106, "Priya", "Bag", "Fashion", 2000, "Pending", "Vijayawada"),
            new Order(107, "Anu", "Headphones", "Electronics", 4000, "Delivered", "Hyderabad"),
            new Order(108, "Ram", "Keyboard", "Electronics", 2500, "Pending", "Chennai")
        );

        // orders.stream()
        //     .filter(o -> o.amount > 5000 && o.status.equals("Delivered"))
        //     .forEach(System.out::println);

        // orders.stream()
        //     .sorted(Comparator.comparingDouble(o -> o.amount))
        //     .forEach(System.out::println);

        // orders.stream()
        //     .mapToDouble(o -> o.amount)
        //     .max()
        //     .ifPresent(System.out::println);

        // orders.stream()
        //     .mapToDouble(o -> o.amount)
        //     .min()
        //     .ifPresent(System.out::println);

        // double total = orders.stream()
        //     .mapToDouble(o -> o.amount)
        //     .sum();

        // System.out.println(total);

        // long count = orders.stream()
        //     .count();

        // System.out.println(count);

        // Map<String, List<Order>> categoryGroups = orders.stream()
        //     .collect(Collectors.groupingBy(o -> o.category));

        // categoryGroups.forEach((category, list) -> {
        //     System.out.println(category + " : " + list);
        // });

        // Map<String, List<Order>> cityGroups = orders.stream()
        //     .collect(Collectors.groupingBy(o -> o.city));

        // cityGroups.forEach((city, list) -> {
        //     System.out.println(city + " : " + list);
        // });

        double average = orders.stream()
            .mapToDouble(o -> o.amount)
            .average()
            .orElse(0);

        System.out.println(average);
    }
}
