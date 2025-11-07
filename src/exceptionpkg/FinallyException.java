package exceptionpkg;

public class FinallyException {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {1,2,3,4,5,6};
		int a=10,b = 0;
		try {
			System.out.println(a/b);
			
			System.out.println(arr[6]);
			
		}
		catch ( ArithmeticException e1) {
			  System.out.println(e1);
			
		}
		catch (StringIndexOutOfBoundsException e2) {
			e2.printStackTrace();
		}
		
       catch (Exception e) {
    	   System.out.println(e);
    	   
       }
		finally {
		for(int i=0;i<arr.length;i++);
		 int i = 0;
		 System.out.println(arr[i]);
		


	}
}
	}

