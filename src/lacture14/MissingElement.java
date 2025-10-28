package lacture14;

public class MissingElement
{
    public static void main(String[] args)
    {
                         //  0,1,2,3,4
        int[] missElement = {1,2,4,5,6};
        int sum = missElement.length+1;

        int expectedSum = sum * ( sum +1 ) / 2;

        int actualTotal = 0;

        for(int i=0; i<missElement.length;i++) actualTotal = actualTotal + missElement[i];

        System.out.println("Missing Element is: " +(expectedSum - actualTotal));
    }
}