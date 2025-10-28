package lacture9;

public class LongArray
{
    public static void main(String[] args)
    {
        long[] numbers = {100000L, 200000L, 300000L, 400000L, 500000L};
        for (int i = 0; i < numbers.length; i++)
        {
            System.out.println("Array of index " + i + ": " + numbers[i]);
        }
    }
}