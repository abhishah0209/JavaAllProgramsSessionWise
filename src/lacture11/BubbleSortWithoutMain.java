package lacture11;

public class BubbleSortWithoutMain
{
    public static void bubbleSort( int[] bubbleSort)
    {
        int length = bubbleSort.length; // Find the Array length
        for (int i = 0; i < length; i++)
        {
            for (int j = 0; j < length - 1 - i; j++)
            {
                if (bubbleSort[j] > bubbleSort[j + 1]) // It will compare it with next value
                {
                    int temp = bubbleSort[j]; // bubblesort value is assigned to temp
                    bubbleSort[j] = bubbleSort[j + 1];
                    bubbleSort[j + 1] = temp;
                }
            }
        }
    }
    public static void main(String[] args)
    {
        int[] bubbleSorts = {12,10,25,9,40,5};
        bubbleSort(bubbleSorts);
        for(int i : bubbleSorts) System.out.print(i + " ");
    }
}
