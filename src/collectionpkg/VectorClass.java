package collectionpkg;

import java.util.Iterator;
import java.util.List;
import java.util.Vector;



public class VectorClass {
	
	
	

		public static void main(String[] args) {
		
		 List li = new Vector();
		
		 li.add("abhinav");
		 li.add(20);
		 li.add("sanju");
		 li.add(39);
		
		 System.out.println(li);
		 
		 		 for(int i=0;i<li.size();i++) {
			 System.out.println(li.get(i));
		 }
		 
		 li.remove(4);
		 System.out.println(li);
		 Iterator<Integer> itr = li.iterator();
		 while (itr.hasNext()) {
			 System.out.println(itr.next());
		 }
		

	}
	}



