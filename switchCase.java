import java.util.Scanner;

public class switchCase {
    public static void main(String[] args) {
        System.out.println("Enter the CC of your bike: 100, 125, 150, 200");
        Scanner input = new Scanner(System.in);
        int ch = input.nextInt();
        switch (ch) {
            case 100:
                System.out.println("Your bike is a commuter type go slow and enjoy the millage:)");
                break;
            case 125:
                System.out.println("Humm! You have some Speed as well as Millage drive Safe!");
                break;
            case 150:
                System.out.println("You've got Sport bike with good CC Use it effectively");
                break;
            case 200:
                System.out.println("Really! you've got stunning and powerful bike!, Watchout for fuel!");
            default:
                System.out.println("Your choice of bike should be according to your purpose.... :)");
                break;
        }
        input.close();
    }
}