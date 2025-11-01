
public class ArthmeticException {
public static void main(String[] args) {
	try {
		int result = 10/0;
		System.out.println(result);
	} catch(ArithmeticException e) {
		System.out.println("Error: the Zero divided by ten");
	}
	finally {
		System.out.println("Arithmetic exception handling completed");
	}
}
}
