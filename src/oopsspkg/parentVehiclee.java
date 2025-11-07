package oopsspkg;

class ParentVehicle {
    int speed = 120;
}

// Child class
class ChildBike extends ParentVehicle {
    int speed = 60;

    public void display() {
        System.out.println("Parent speed: " + super.speed); // 120
        System.out.println("Child speed: " + this.speed);   // 60
    }
}

// Main class
public class parentVehiclee {
    public static void main(String[] args) {
        ChildBike bike = new ChildBike();
        bike.display();
    }
}
