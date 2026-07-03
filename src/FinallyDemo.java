public class FinallyDemo {

    public static int testFinally() {
        try {
            System.out.println("In try");
            return 5;
        } catch (Exception e) {
            System.out.println("In catch");
        } finally {
            System.out.println("In finally");
            return 10;
        }
    }

    public static int risky(int x) {
        try {
            int result = 10 / x;
            return result;
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
            return -1;
        } finally {
            System.out.println("Finally executed");
            return -2;
        }
    }

    public static void main(String[] args) {
        System.out.println("testFinally() returned: " + testFinally());
        System.out.println();
        System.out.println("risky(0) returned: " + risky(0));
        System.out.println();
        System.out.println("risky(2) returned: " + risky(2));
    }
}
