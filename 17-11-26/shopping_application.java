interface Welcome {
    void display();
}

interface GST {
    double calculate(double price);
}

interface Bill {
    double total(double price, int quantity);
}

interface Discount {
    double calculate(double price);
}

interface FinalBill {
    double payable(double price);
}

public class Main {
    public static void main(String[] args) {

        // 1. Welcome message - No parameters
        Welcome w = () -> System.out.println("Welcome to Online Shopping!");
        w.display();

        // 2. Calculate 18% GST - One parameter
        GST g = price -> price * 0.18;
        System.out.println("GST: " + g.calculate(1000));

        // 3. Calculate total bill - Multiple parameters
        Bill b = (price, quantity) -> price * quantity;
        double total = b.total(1000, 2);
        System.out.println("Total Bill: " + total);

        // 4. Calculate 10% discount - Single expression
        Discount d = price -> price * 0.10;
        double discount = d.calculate(total);
        System.out.println("Discount: " + discount);

        // 5. Final payable amount - Multiple statements
        FinalBill f = price -> {
            double dis = price * 0.10;
            double finalAmount = price - dis;
            return finalAmount;
        };

        System.out.println("Final Payable Amount: " + f.payable(total));
    }
}
