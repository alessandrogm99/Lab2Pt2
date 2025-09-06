import java.util.Scanner;

/**
 * Reads meal cost, computes tax (6.75%), tip (20%), and total.
 *
 * @author Alessandro Greco Munoz
 * @version v1.1
 * @since 2025-09-05
 */
public class ProChall13 {
    public static void main(String[] args) {
        final double TAX = 0.0675;
        final double TIP = 0.20;

        Scanner in = new Scanner(System.in);

        System.out.print("Enter meal amount: $");
        double meal = in.nextDouble();

        double taxAmount = meal * TAX;
        double tipAmount = meal * TIP;
        double total = meal + taxAmount + tipAmount;

        System.out.printf("The tax is: $%,.2f%n", taxAmount);
        System.out.printf("The tip amount is: $%,.2f%n", tipAmount);
        System.out.printf("The meal cost with tax and tip is: $%,.2f%n", total);

        in.close();
    }
}
