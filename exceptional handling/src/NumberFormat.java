
public class NumberFormat {

	public static void main(String[] args) {
	   try {
		   int num = Integer.parseInt("abc");
	   } catch(NumberFormatException e) {
		   System.out.println("Number format problem " + e.getMessage());
	   }
	   finally {
		   System.out.println("Number format exception handling completed");
	   }
	}
	
}
