package oopsspkg;

public class WithOutKeyword {
	String name;
	int rollno;
	public WithOutKeyword (String name,int rollno){
	 this.name=  name;
	 this.rollno = rollno;
}
public void display() {
	System.out.println("Name : "+name);
	System.out.println("Rollno : "+rollno);
}



	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WithOutKeyword  obj = new WithOutKeyword ("abhinav",25);	
        obj.display();


	}

}
