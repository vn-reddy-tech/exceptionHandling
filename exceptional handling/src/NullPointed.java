
public class NullPointed {

	public static void main(String[] args) {
		String text = null;
		try {
			System.out.println(text.length());
		} catch(NullPointerException e) {
			System.out.println("Null pointed problem " + e.getMessage());
		}
		finally {
			System.out.println("Null pointed exception handling completed");
		}
	}
	
}
