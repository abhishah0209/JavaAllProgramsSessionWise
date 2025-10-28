package lacture12;

public class FindMinMax
{
    public static void findMinMax( int[] findMin)
    {
        int min = findMin[0];
        int max = findMin[0];

        for (int i=1; i< findMin.length; i++)
        {
            if(findMin[i] > max) // This will check first that value which is store in i is greater than
            {
                max = findMin[i];
            }
            if(findMin[i] < min)
            {
                min = findMin[i];
            }
        }
        System.out.println("Minimum value: " + min);
        System.out.println("Maximum value: " + max);
    }
    public static void main(String[] args)
    {
        int [] findMin = {1,5,2,4,10,15,20,29,17};
        findMinMax(findMin);
    }
}
