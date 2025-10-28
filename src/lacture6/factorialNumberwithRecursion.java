package lacture6;

public class factorialNumberwithRecursion
{
    public static int factor(int num)
    {
        int fact = 1;

        for (int i = 1; i<=num; i++)
        {
            fact = fact * i;
            System.out.println("Factorial Number is: " +fact);
        }
        return fact;
    }

    public static int recursion(int num)
    {
        if (num == 1)
        {
            return num * recursion(num-1);
        }
        return 1;
    }

    public static void main(String[] args)
    {
        int result = recursion(5);
        System.out.println("Your Factorial Number is: " +result);
    }
}
