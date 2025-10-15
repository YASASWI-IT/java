import java.util.Scanner;
public class LinearSearch {
    public static void main(String[] args) {
        int[] arr = {3, 8, 2, 5, 9, 4};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter element to search: ");
        int key = sc.nextInt();
        boolean found = false;
        for (int n : arr) {
            if (n == key) {
                found = true;
                break;
            }
        }
        System.out.println(found ? "Found" : "Not found");
        sc.close();
    }
}