package lacture4.Conditional;

public class SwapNumberWihtoutVariable
{
    public static void main(String[] args) {
        int a = 15, b = 20;

        a = a + b; // ( 15 + 20 ) a = 35
        b = a - b; // ( 35 - 20 ) b = 15
        a = a - b; // ( 35 - 15 ) a = 20

        System.out.println("After Swap A value is: " +a);
        System.out.println("After Swap B value is: " +b);

    }
}
