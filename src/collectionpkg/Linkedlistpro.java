package collectionpkg;
import java.util.Iterator;
import java.util.LinkedList;

public class Linkedlistpro {

	public static void main(String[] args) {
	
	 LinkedList<Integer> li = new LinkedList<Integer>();
	 LinkedList<Integer> li1 = new LinkedList<Integer>();
	 li.add(10);
	 li.add(20);
	 li.add(100);
	 li.add(39);
	
	 System.out.println();
	 System.out.println(li.get(3));
	 System.out.println("Datas are : ");
	 for (int data : li) {
		 System.out.println(data);
	 }
	 li.add(70);
	 li.add(200);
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
