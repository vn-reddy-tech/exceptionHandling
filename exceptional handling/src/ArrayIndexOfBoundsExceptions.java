
public class ArrayIndexOfBoundsExceptions {

	public static void main(String[] args) {
		int[] number = {1,2,3,4};
		try {
			System.out.println(number[5]);
		} catch (ArrayIndexOutOfBoundsException  e) {
			System.out.println("Array index out of Bound");
		}
		finally {
			System.out.println("Array index out of bound handling completed");
		}
	}
	
}
