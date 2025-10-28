package lacture6;

public class factorialNumWithoutMain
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

    public static void main(String[] args)
    {
        factorialNumWithoutMain.factor(6);
    }
}
