import java.util.Scanner;
public class Armstrong {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        int number = n;
        int result = 0;
        while (n != 0) {
            int digit = n % 10;
            result += Math.pow(digit, 3);
            n /= 10;
        }
        if (result == number) {
            System.out.println(number + " is an Armstrong number.");
        } else {
            System.out.println(number + " is not an Armstrong number.");
        }
        sc.close();
    }  
}
