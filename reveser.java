import java.util.Scanner;
public class reveser {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        int result = 0;
        while (n != 0) {
            int digit = n % 10;
            result = result * 10 + digit;
            n = n / 10;
        }
        System.out.println("Reversed number: " + result);
        sc.close();
    }
} 