package lacture13;

public class StaticNonLoop
{
    public static void main(String[] args)
    {
        LoopUtility.factorialNumber(5);
        LoopUtility.palindromeNumber(121);

        LoopUtility obj = new LoopUtility();
        int result = obj.ReversNumber(12345);
        System.out.println("Your Revers Number is: " +result);

        LoopUtility.fibonacci(5);
    }
}
