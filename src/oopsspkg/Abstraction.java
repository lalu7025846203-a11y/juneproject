package oopsspkg;
abstract class Vechicles{
	abstract public void start();
	public void speed() {
		System.out.println("120");
	}
}
class Bikes extends Vechicles {
	public void start() {
		System.out.println("kick to start");
	}
}
class car extends Vechicles{
	public void start() {
		System.out.println("self start");
	}
}
public class Abstraction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		car obj = new car();
		obj.speed();
		obj.start();
		

	}

}
