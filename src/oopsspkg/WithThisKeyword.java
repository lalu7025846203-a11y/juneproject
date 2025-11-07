package oopsspkg;

public class WithThisKeyword {
	String name;
	int rollno;
	public  WithThisKeyword (String name,int rollno){
	 this.name=  name;
	 this.rollno = rollno;
}
public void display() {
	System.out.println("Name : "+name);
	System.out.println("Rollno : "+rollno);
}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WithThisKeyword obj = new WithThisKeyword("abhinav",25);	
        obj.display();


	}

}
