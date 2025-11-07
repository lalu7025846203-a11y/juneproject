package oopsspkg;
class Laptop{
	String brand;
	
	public void operatingSystem() {
		System.out.println("window");
	}
}
class hp extends Laptop{
	int price = 50000;
	public void proccessor() {
		System.out.println("AMD Ryzen 5 7000S AMD RADEON Graphics");
	}
}

public class SingleInheritancelap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        hp obj = new hp();
        System.out.println("price is : "+obj.price);
        System.out.println("brand is : "+(obj.brand =" hp"));
        obj.operatingSystem();
        obj.proccessor();
        
	}

}
