package controlstatement;

public class SwitchStatement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     char month='J';
     switch (month) {
     case 'A': System.out.println("month is jan");
     break;
     case 'B': System.out.println("month is feb");
     break;
     case 'C': System.out.println("month is march");
     break;
     case 'D': System.out.println("month is april");
     break;
     case 'E': System.out.println("month is may");
     break;
     case 'F': System.out.println("month is june");
     break;
     case 'G': System.out.println("month is july"); 
     break;
     case 'H': System.out.println("month is augest");
     break;
     case 'I': System.out.println("month is sept");
     break;
     case 'J': System.out.println("month is nov");
     break;
     case 'K': System.out.println("month is dec");
     break;
     
    default:System.out.println("month is not valied");
	}
	}
}
