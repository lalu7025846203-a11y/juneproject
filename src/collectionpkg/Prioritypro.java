package collectionpkg;

import java.util.Iterator;
import java.util.PriorityQueue;



public class Prioritypro {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 PriorityQueue<String> ob = new  PriorityQueue<String>();
		   ob.add("Abhinav");
		   ob.add("26");
		   ob.add("Suresh");
		   ob.add("30");
		   Iterator itr = ob.iterator();
		   while (itr.hasNext()) {
				 System.out.println(itr.next());
			 }
		  
	}
	}
