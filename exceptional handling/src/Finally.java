
public class Finally {

	public static void main(String[] args) {
		try {
			int[] arr = new int[3];
			arr[5] = 10;
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Error: array index out of range");
		}
		finally {
			System.out.println("this will always run");
		}
	}
	
}
