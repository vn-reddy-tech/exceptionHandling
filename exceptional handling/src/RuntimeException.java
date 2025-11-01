class AgeNotValidException extends Exception {
    AgeNotValidException(String message) {
        super(message);
    }
}

class Example8 {
    static void validateAge(int age) throws AgeNotValidException {
        if (age < 18) {
            throw new AgeNotValidException("Age must be 18 or above");
        }
        System.out.println("Valid age");
    }

    public static void main(String[] args) {
        try {
            validateAge(15);
        } catch (AgeNotValidException e) {
            System.out.println("Caught custom exception: " + e.getMessage());
        }
    }
}
