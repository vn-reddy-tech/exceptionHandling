
public class tryCatch {

	public static void main(String[] args) {
		System.out.println("Program Start");
		
		try {
			int a = 10/0;
		} catch(ArithmeticException e) {
			System.out.println("Error: cannot divided by Zero");
		}
		
		System.out.println("Program End");
	}
	
}
