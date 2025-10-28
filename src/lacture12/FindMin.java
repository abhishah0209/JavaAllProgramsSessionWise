package lacture12;

public class FindMin
{
    public static void main(String[] args)
    {
        // Array Numbers  0,1,2,3,4,5,6,7,8,9,10
        int [] findMin = {1,5,2,4,10,15,20,29,17};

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
        System.out.println("Your Minimum value is: " +min);
        System.out.println("Your Maximum value is: " +max);
    }
}