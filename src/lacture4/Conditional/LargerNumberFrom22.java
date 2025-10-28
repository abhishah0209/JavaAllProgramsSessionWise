package lacture4.Conditional;

import java.util.Scanner;

public class LargerNumberFrom22
{
    static int LargerNumber(int a, int b)
    {
        if (a > b)
        {
            return a;
        }
        else
        {
            return b;
        }
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        int larger = LargerNumber(num1,num2);

        System.out.print("Larger Number is: " +larger);
    }
}
