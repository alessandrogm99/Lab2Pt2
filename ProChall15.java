import java.util.Scanner;

/**
 * Reads number of shares and price per share; computes cost, commission, and total.
 *
 * @author Alessandro Greco Munoz
 * @version v1.1
 * @since 2025-09-05
 */
public class ProChall15 {
    public static void main(String[] args) {
        final double COMM_RATE = 0.02;

        Scanner in = new Scanner(System.in);

        System.out.print("Enter number of shares: ");
        int numShares = in.nextInt();

        System.out.print("Enter price per share: $");
        double pricePerShare = in.nextDouble();

        double totalCostShares = numShares * pricePerShare;
        double commission = totalCostShares * COMM_RATE;
        double total = totalCostShares + commission;

        System.out.printf("Total cost of shares are: $%,.2f%n", totalCostShares);
        System.out.printf("Commission cost is: $%,.2f%n", commission);
        System.out.printf("Total Cost is: $%,.2f%n", total);

        in.close();
    }
}
