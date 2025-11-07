package methodsandconstructor;

public class RectangleConstructor {
	//instance variable
	int length,breadth;
	float areaOfRect;
	
      //default constructor
	public RectangleConstructor() {
		length=10;
		breadth=20;
		 areaOfRect=length*breadth;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 RectangleConstructor ob = new  RectangleConstructor();
	}

}
