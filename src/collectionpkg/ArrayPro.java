package collectionpkg;



import java.util.ArrayDeque;

public class ArrayPro {



	public class Prioritypro {
		public static void main(String[] args) {
			// TODO Auto-generated method stub
			 ArrayDeque<String> ob = new   ArrayDeque<String>();
			   ob.add("Abhinav");
			   ob.add("26");
			   ob.add("Suresh");
			   ob.add("30");
				System.out.println(ob);
				ob.poll();
				System.out.println(ob);
				 ob.addFirst("Ammu");
				 ob.addLast("Anu");
				 System.out.println(ob);
				 System.out.println("Top Element:"+(ob.peek()));
				 System.out.println("first Element:"+(ob.peek()));
				 System.out.println("last Element:"+(ob.peek()));
				 
				 System.out.println("Deleted Element:"+(ob.peek()));
				 System.out.println(ob);
				 ob.pollLast();
				 System.out.println(ob);




				

}
	}
	

}
