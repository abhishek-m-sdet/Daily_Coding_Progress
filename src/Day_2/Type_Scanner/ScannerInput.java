package Day_2.Type_Scanner;
import java.util.Scanner;


/*
 * public class ScannerInput { public static void main(String[] args) { Scanner
 * inp = new Scanner(System.in);
 * 
 * System.out.print("Enter your Lucky number: "); int lucky =
 * inp.next().charAt(0);
 * 
 * System.out.print("Enter your love number: "); int love = inp.nextInt();
 * 
 * System.out.println("Your lucky number is:" +(lucky+love)); inp.close(); }
 * 
 * }
 */

/*
 * Enter your Lucky number: A Enter your love number: 1 Your lucky number is:66
 */

public class ScannerInput {
	public static void main(String[] args) {
		Scanner sh = new Scanner(System.in);
		System.out.print("Tell me your age:");
		int age = sh.nextInt();
		sh.nextLine();
		System.out.print("Tell me your firstname: ");
		String name = sh.nextLine();
		System.out.print("Type Last name Please: ");
		char lastname = sh.next().charAt(0);
		System.out.print("What percentage are you accpeting : ");
		float per = sh.nextFloat();
		System.out.print("Tell me your addhar number buddy : ");
		long adhar = sh.nextLong();
		System.out.print("Tell me pie value to verify ur human : ");
		double verify = sh.nextDouble();
		System.out.print("Do you like our org say True/False : ");
		boolean say = sh.nextBoolean();
		System.out.println("The bio is : "+name+" "+lastname+"\nage is: "+age+"\nYou got this percantage: "
		+per+"\nYour addhar number is: "+adhar+"\nAre you human: "+verify+"\nThanks for ur opninon on our org: "+say);		
	}
	
}

/*
 * Type Last name Please: MB What percentage are you accpeting : 9 Tell me your
 * addhar number buddy : 99568783164544 Tell me pie value to verify ur human :
 * 9345645 Do you like our org say True/False : False The bio is : Abhishek M
 * age is: 23 You got this percantage: 9.0 Your addhar number is: 99568783164544
 * Are you human: 9345645.0 Thanks for ur opninon on our org: false
 */






















