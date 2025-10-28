package lacture13;

public class ArrayUtility
{
    public void bubbleSort(int[] bubbleSort)
    {
        int length = bubbleSort.length;
        for (int i = 0; i < length; i++) {
            for (int j = 0; j < length - 1 - i; j++) {
                if (bubbleSort[j] > bubbleSort[j + 1]) {
                    int temp = bubbleSort[j];
                    bubbleSort[j] = bubbleSort[j + 1];
                    bubbleSort[j + 1] = temp;
                }
            }
        }
    }
    public static void linearSearch( int[] number, int element)
    {
        int index = -1;
        for (int i=0; i<number.length;i++)
        {
            if(number[i] == element)
            {
                index = i;
            }
        }
        System.out.println("Find the Index Number: " +index);
    }
    public void duplicateValue(int [] duplicate)
    {
        for (int i= 0; i < duplicate.length-1 ; i++)
        {
            for (int j =i+1; j<duplicate.length; j++)
            {
                if(duplicate[i] == duplicate[j])
                {
                    System.out.println( "Duplicate Values are: " +duplicate[i] + " ");
                    break;
                }
            }
        }
    }
}
