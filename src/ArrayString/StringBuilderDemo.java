package ArrayString;

public class StringBuilderDemo {

    public static void main(String[] args) {
        StringBuilder name1 = new StringBuilder("anjana");
        StringBuffer name2 = new StringBuffer("nair");

       
        name1.append(name2);
        System.out.println(name1); 

        
        name1.append("house");
        System.out.println(name1); 
    }
}


		
	


