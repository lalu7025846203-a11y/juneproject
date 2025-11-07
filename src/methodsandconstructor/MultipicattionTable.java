package methodsandconstructor;

public class MultipicattionTable {
    public void multiTable(int num) {
    	for(int i=1;i<=10;i++){
    		System.out.println(i+"*"+num+"="+(num*i));
    		
    	}
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MultipicattionTable obj = new MultipicattionTable();
				obj.multiTable(9);
		

	}

}
