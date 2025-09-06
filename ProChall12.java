import java.util.Scanner;

/**
 * Reads a city name and displays: length, upper-case, lower-case, first char.
 *
 * @author Alessandro Greco Munoz
 * @version v1.1
 * @since 2025-09-05
 */
public class ProChall12 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a city: ");
        String city = in.nextLine();

        System.out.println("\nThe city entered has: " + city.length() + " characters");
        System.out.println("In upper case: " + city.toUpperCase());
        System.out.println("In lower case: " + city.toLowerCase());
        System.out.println("First character: " + city.charAt(0));

        in.close();
    }
}
