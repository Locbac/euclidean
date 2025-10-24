package euclidean;

public class PrimeTesterHelper {
    /**
     * @param args the command line arguments, we expect user supplied
     *             integer X
     */

    public static void main(String[] args) {
        try {
            if (args.length != 1) {
                System.out.println("Usage: java PrimeTester X");
                return;
            }
            int x = Integer.parseInt(args[0]);
            if (isPrime(x)) {
                System.out.println(x + " is a prime number.");
            } else {
                System.out.println(x + " is not a prime number.");
            }
        } catch (NumberFormatException e) {
            System.out.println("One of the command line arguments is not an integer");
        }
    }

    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}

