package test;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Hello {

	public static void main(String[] args) {
		System.out.println("Bonjour et bienvenue dans mon programme Java");
		
		Scanner scan = new Scanner(System.in);
		String lastname, firstname;
		
		Pattern p = Pattern.compile("^[a-zA-Z]+$"); 
		while (true){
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