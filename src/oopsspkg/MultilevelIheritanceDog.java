package oopsspkg;

class P_Animals{
	String color;
	public void eat() {
	 System.out.println("eating...");
	}
}

class P_Dogs extends P_Animals{
	String bread = "pug";
	public void sound() {
    	System.out.println("barking...");
    	
    }
    	   	
}
    
public class MultilevelIheritanceDog extends  P_Dogs{
	int age = 1;
	public void hobby() {
		System.out.println("playing");
	}

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		MultilevelIheritanceDog dog = new MultilevelIheritanceDog();
	
		System.out.println("bread = "+(dog.bread));
		System.out.println("color = "+(dog.color = "grey"));
		System.out.println("age = "+(dog.age));
    	dog.hobby();
		dog.sound();
		dog.eat();
		
		

	}

}
