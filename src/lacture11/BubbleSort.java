package lacture11;

public class BubbleSort
{
    public static void main(String[] args)
    {
        int [] bubbleSort = {12,10,25,9,40,5};
        int length = bubbleSort.length; // Find the Array length

        for(int i=0;i<length;i++)
        {
            for (int j=0;j<length-1-i;j++)
            {
                if(bubbleSort[j] > bubbleSort[j+1]) // It will compare it with next value
                {
                    int temp = bubbleSort[j]; // bubblesort value is assigned to temp
                    bubbleSort[j] = bubbleSort[j+1];
                    bubbleSort[j+1] = temp;
                }
            }
        }
        for(int i :bubbleSort) System.out.print(i + " ");
    }
}
