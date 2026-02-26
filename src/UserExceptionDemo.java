import java.util.Scanner;
class NegativeNumberException extends Exception {
    public NegativeNumberException(String msg) {
        super(msg);
    }
}
class TestNumber {
    void processInput(int num) throws NegativeNumberException {
        if (num < 0)
            throw new NegativeNumberException("number should be positive");
        else
            System.out.println("Double value: " + (num * 2));
    }
}
public class UserExceptionDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TestNumber t = new TestNumber();

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        try {
            t.processInput(n);
        }
        catch (NegativeNumberException e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: " + e);
        }

        sc.close();
    }
}
