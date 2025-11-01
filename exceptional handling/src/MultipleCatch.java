
public class MultipleCatch {

	public static void main(String[] args) {
		try {
			int[] num = new int[2];
			System.out.println(num[5]);
			int result = 10/0;
		} catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("array index out of Bounds Exception");
		} catch(ArithmeticException e) {
			System.out.println("Arithmetic exception");
		}
		
		finally {
			System.out.println("Multip-le catch exception handling completed");
		}
		
	}
	
}
