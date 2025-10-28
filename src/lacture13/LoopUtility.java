package lacture13;

public class LoopUtility
{
    public static void factorialNumber(int number)
    {
        int fact = 1;

        for ( int i=1; i<=number; i++)
        {
            fact= fact * i;
        }
        System.out.println("Your Factorial Number is: " +fact);
    }
    public static void palindromeNumber(int number)
    {
        int temp = number;
        int revers = 0;

        while(temp!=0)
        {
            int digit = temp % 10;
            revers = revers * 10 +digit; //
            temp = temp / 10;
        }
        if (revers == number)
        {
            System.out.println("Your Number " +number +" is Palindrome Number");
        }
        else
        {
            System.out.println("Your Number " +number +" is not Palindrome Number");
        }
    }
    public int ReversNumber(int number)
    {
        int revers = 0;
        while (number!= 0)
        {
            int digit = number % 10;
            revers = revers * 10 + digit;
            number = number / 10;
        }
        return revers;
    }
    public static int fibonacci(int n)
    {
        int a = 0; int b = 1;
        System.out.print(a +" " +b + " ");
        for(int i=1; i<=n;i++)
        {
            int c = a+b;
            System.out.print(c +" ");
            a = b;
            b = c;
        }
        return n;
    }
}
