package collectionpkg;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class StackPro {
	

	

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			   Stack li = new Stack();
			   //ArrayList<Integer> li= new ArrayList<Integer>();
			   li.push("Abhinav");
			   li.push("Gautham");
			   li.push("Suresh");
			   li.push("Sajitha");
			   li.push("Mishal");

			System.out.println(li);
			
			   li.push("15");
			   li.push("25");
			   
			   for(int i=0;i<li.size();i++) {
					System.out.println(li.get(i));
					}
			   //remove top element
			   li.pop();
				System.out.println(li);
				System.out.println("Top Element:"+(li.peek()));


		}

	}


