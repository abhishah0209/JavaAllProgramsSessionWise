package lacture12;

import java.util.Arrays;

public class MaxMinSecondWithout
{
    public static void MaxMinSecond(int[] findMax)
    {
        Arrays.sort(findMax);
        System.out.println("Your second minimum number is: " + findMax[2]);
        System.out.println("Your second maximum number is: " + findMax[findMax.length-2]);
    }

    public static void main(String[] args)
    {
        int [] findMin = {1,5,2,4,10,15,20,29,17};
        MaxMinSecond(findMin);
    }
}
