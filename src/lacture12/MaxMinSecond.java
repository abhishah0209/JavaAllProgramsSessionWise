package lacture12;

import java.util.Arrays;

public class MaxMinSecond
{
    public static void main(String[] args)
    {
        int[] minMx = {1, 5, 2, 4, 10, 15, 20, 29, 17};

        Arrays.sort(minMx); // this is internal package to sort the values

        System.out.println("Your second minimum number is: " + minMx[2]);
        System.out.println("Your second maximum number is: " + minMx[minMx.length-2]);
    }
}