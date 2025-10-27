
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Test {

    public static boolean containsNumbersPatternMatcher(String input) {
        Pattern p = Pattern.compile("^-?\\d+$");
        Matcher m = p.matcher(input);
        return m.matches();
    }
    
    public static void main(String [] args){
        Scanner scan = new Scanner(System.in);
        int number;
        
        while (true) {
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
                break;
            }
        }
        

        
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
        scan.close();
        
    }

}
