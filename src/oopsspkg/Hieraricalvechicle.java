package oopsspkg;

class P_Vechicles{
	String company;
	
	public void fuel() {
		System.out.print("petrol");
	}
}
class C_Car extends P_Vechicles{
	String color = "white";
	public void speed() {
		System.out.println("minimum 60");
		
	}
}
class C_bike extends P_Vechicles{
	int Price = 60000;
	public void start() {
		System.out.println("key stats");
	}
}
public class Hieraricalvechicle {
	

	
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C_Car ob = new C_Car();
		C_bike obj = new C_bike();
		System.out.println("company = "+ (ob.company = "maruthi"));
		System.out.println("color = "+(ob.color));
		ob.fuel();
		ob.speed();
		System.out.println("company = "+ (obj.company = "duke"));
		System.out.println("price = "+ (obj.Price ));
		obj.fuel();
		obj.start();
	}

}
