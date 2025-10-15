import java.util.Scanner;
public class PrimeSeries {
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of primes to generate: ");
        int count = sc.nextInt(), num = 2, generated = 0;
        while (generated < count) {
            if (isPrime(num)) {
                System.out.print(num + " ");
                generated++;
            }
            num++;
        }
        System.out.println();
        sc.close();
    }
}