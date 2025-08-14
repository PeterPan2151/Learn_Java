import java.util.Scanner;

public class Adding {
    public static void main(String[] args) {
        Scanner myScan = new Scanner(System.in);
        int num1, num2;

        System.out.println("Enter first number:");
        num1 = myScan.nextInt();

        System.out.println("Enter second number:");
        num2 = myScan.nextInt();

        System.out.println("The result is: " + (num1 + num2));
        myScan.close();

    }
}
