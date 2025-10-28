package lacture13;

public class StaticNonStaticArray
{
    public static void main(String[] args)
    {
        // Bubble Sorted Array
        ArrayUtility obj = new ArrayUtility();
        int[] bubbleSort = {12, 10, 25, 9, 40, 5};
        obj.bubbleSort(bubbleSort);
        System.out.print("Bubble Sorted Array: ");
        for (int i : bubbleSort) { System.out.print(i + " "); }
        // Give space between two different result
        System.out.println(" ");
        System.out.println(" ");
        // Print Linear Search data
        int [] number = {10,20,30,40,55};
        int element = 55;
        ArrayUtility.linearSearch(number,element);
        // Give space between two different result
        System.out.println(" ");
        // Find out the Duplicate Value
        ArrayUtility obj1 = new ArrayUtility();
        int[] duplicateVal = {1, 5, 2, 4, 1, 5, 20, 2, 17};
        obj1.duplicateValue(duplicateVal);
    }
}