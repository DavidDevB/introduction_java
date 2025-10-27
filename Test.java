
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Test {

    public static boolean containsNumbersPatternMatcher(String input) {
        /**
         * Checks if an input matches the regex pattern. Returns a boolean.
         */
        Pattern p = Pattern.compile("^-?\\d+$");
        Matcher m = p.matcher(input);
        return m.matches();
    }
    
    public static void main(String [] args) {
        
        int number;
        
        while (true) {
            /**
             * First, allow the user to enter an integer as an argument when executing the program.
             */
            if (args.length == 1) {
                if (containsNumbersPatternMatcher(args[0])) {
                    number = Integer.parseInt(args[0]);
                    break;
                }
                else {
                    throw new IllegalArgumentException("Enter a integer");
                }
            }
            else if (args.length > 1) {
            throw new IllegalArgumentException("Enter only one number");
            }
            else {
                /**
                 * If there is no argument, asks the user to enter a number.
                 */
                Scanner scan = new Scanner(System.in);
                while (true) {
                System.out.println("Enter an integer: ");
                    if (scan.hasNextInt()) {
                        number = scan.nextInt();
                        break;
                    } else {
                        System.out.println("Please enter an integer.");
                        scan.next();
                    }
                }
                scan.close();
                break;
            }
        }
        
        /**
         * Conditions that checks if the number is positive, negative, egual to zero and odd or even.
         * Prints the results.
         */
        String is_pos_or_neg;
        if (number < 0) {
            is_pos_or_neg = "negative";
        }
        else if (number == 0) {
            is_pos_or_neg = "zero";
        }
        else {
           is_pos_or_neg = "positive";
        }
        String is_even_or_odd;
        if (number % 2 == 0) {
            is_even_or_odd = "even";
        }
        else {
            is_even_or_odd = "odd";
        }
        if (is_pos_or_neg == "zero") {
            System.out.println("The number is " + is_pos_or_neg);
        }
        else {
            System.out.println("The number is " + is_pos_or_neg + " and " + is_even_or_odd);
        }
    }
}
