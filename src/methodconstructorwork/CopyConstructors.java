package methodconstructorwork;

public class CopyConstructors {
	

    int id;
    String name;

    // Parameterized constructor
    CopyConstructors(int i, String n) {
        id = i;
        name = n;
    }

    // Copy constructor
    CopyConstructors(CopyConstructors obj) {
        id = obj.id;
        name = obj.name;
    }

    void display() {
        System.out.println("ID: " + id + ", Name: " + name);
    }

    public static void main(String[] args) {
        // Create first object
    	 CopyConstructors obj1 = new  CopyConstructors(101, "Abhinav");

        // Create second object by copying obj1
    	 CopyConstructors obj2 = new  CopyConstructors(obj1);

        System.out.println("Details of first object:");
        obj1.display();

        System.out.println("Details of second (copied) object:");
        obj2.display();
    }
}



