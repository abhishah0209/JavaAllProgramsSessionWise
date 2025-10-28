package lacture9;

public class IntArrayPrimitiveType
{
    public static void main(String[] args)
    {
        // First way of array declaration
        int[] number = new int[5];  // Declare and create an array of integers with 5 elements
        number[0] = 10; // Assign values to the array
        number[1] = 20;
        number[2] = 30;
        number[3] = 40;
        number[4] = 50;
        // Second way of array declaration
        int[] numbers = {10, 20, 30, 40, 50};
        for (int i = 0; i < numbers.length; i++)
        {
            System.out.println("Array of index " + i + ": " + numbers[i]);
        }
    }
}