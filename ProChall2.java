import java.util.Scanner;

/**
 * Reads first, middle, and last name; prints full name and initials.
 *
 * @author Alessandro Greco Munoz
 * @version v1.1
 * @since 2025-09-05
 */
public class ProChall2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter your first name: ");
        String first = in.nextLine();

        System.out.print("Enter your middle name: ");
        String middle = in.nextLine();

        System.out.print("Enter your last name: ");
        String last = in.nextLine();

        char firstInit = Character.toUpperCase(first.charAt(0));
        char middleInit = Character.toUpperCase(middle.charAt(0));
        char lastInit = Character.toUpperCase(last.charAt(0));

        System.out.println("\nMy name is: " + first + " " + middle + " " + last);
        System.out.println("My initials are: " + firstInit + middleInit + lastInit);

        in.close();
    }
}
