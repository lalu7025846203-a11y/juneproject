package exceptionpkg;
import java. util.Scanner;

public class Votting {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Scanner scan = new Scanner(System.in);
    System.out.println("Enter age age :");
    int age = scan.nextInt();
    if(age<=18){
    	throw new AgeLimitException("Invalid Age");
    	
    }
    else {
    	System.out.println("welcome");
    	
    }
}
}