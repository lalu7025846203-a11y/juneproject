package basicpkg;

public class Instandstaticvariable {
	//instance variable
	//variable declaration
	String name;
	int age;
	String email;
	//static variable
	//variable declaration with initialization
	static String course="Testing";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//object creation
		Instandstaticvariable stud1 = new Instandstaticvariable();
		
		System.out.println("Student Name = "+(stud1.name="abhi"));
		System.out.println("Student Age = "+(stud1.age=22));
		System.out.println("Student Email = "+(stud1.email="abhi@gamil.com"));
		System.out.println("course = "+course);

		Instandstaticvariable stud2 = new Instandstaticvariable();
		

		System.out.println("Student Name = "+(stud2.name="shythya"));
		System.out.println("Student Age = "+(stud2.age=19));
		System.out.println("Student Email = "+(stud2.email="shythya@gamil.com"));
		System.out.println("course = "+(course = "developer"));
	}

}
