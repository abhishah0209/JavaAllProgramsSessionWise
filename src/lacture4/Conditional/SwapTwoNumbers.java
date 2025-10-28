package lacture4.Conditional;

public class SwapTwoNumbers
{
    public static void main(String[] args) {
        int a =10;
        int b = 20;
        int c;

        c = a;
        a = b;
        b = c;

        System.out.println("After Swap A value is: " +a);
        System.out.println("After Swap B value is: " +b);
    }
}