import java.util.Scanner;
public class ReverseStringManual {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        char[] arr = s.toCharArray();
        String rev = "";
        for (int i = arr.length - 1; i >= 0; i--) {
            rev += arr[i];
        }
        System.out.println("Reversed string: " + rev);
        sc.close();
    }
}