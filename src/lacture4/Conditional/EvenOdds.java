package lacture4.Conditional;

import java.util.Scanner;

public class EvenOdds
{
    static void checkEvenOdd(int number)
    {
        if (number % 2 == 0) {
            System.out.println(number + " is Even.");
        } else {
            System.out.println(number + " is Odd.");
        }
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        // Get number input from user
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Call the function
        checkEvenOdd(num);

        sc.close();
    }
}
