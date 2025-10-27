
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Hello {
	/** 
	 * Hello class welcoming the user and asking him/her to enter his/her first and last names, then displays them.
	*/
		
	public static void main(String[] args) {
		System.out.println("Bonjour et bienvenue dans mon programme Java");
		
		Scanner scan = new Scanner(System.in);
		String lastname, firstname;
		
		Pattern p = Pattern.compile("^[a-zA-Z]+$"); 
		while (true){
			/**
			 * Asks the lastanme then keep it in a variable.
			 */
			System.out.println("Quel est votre nom?");
			lastname = scan.nextLine();
			Matcher m = p.matcher(lastname);
			if (m.matches()) {
				break;
			}
			else {
				System.out.println("Please enter only letters.");
			}
			
		}
		while (true) {
			/**
			 * Asks the firstanme then keep it in a variable.
			 */
			System.out.println("Quel est votre prénom?");
			firstname = scan.nextLine();
			Matcher m = p.matcher(firstname);
			if (m.matches()) {
				break;
			}
			else {
				System.out.println("Please enter only letters.");
			}
		}
		
		System.out.println("Bienvenue " + lastname + " " + firstname);
		scan.close();
		}
	}