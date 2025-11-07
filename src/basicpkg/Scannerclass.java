package basicpkg;

import java.util.Scanner;

public class Scannerclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name;
		int id;
		float mark;
		Scanner scan = new Scanner(System.in) ;
		System.out.println("Enter your Name:");
		name = scan.next();
		
		
		System.out.println("Enter your id:");
		id = scan.nextInt();
		
		
		System.out.println("Enter your mark:");
		mark = scan.nextFloat();
		
		System.out.println("name:"+name);
		System.out.println("id:"+id);
	    System.out.println("mark:"+mark);
		
		
		
		

	}

}
