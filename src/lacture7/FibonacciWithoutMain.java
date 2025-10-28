package lacture7;

public class FibonacciWithoutMain
{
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
    public static void main(String[] args)
    {
        FibonacciWithoutMain.fibonacci(5);
    }
}
