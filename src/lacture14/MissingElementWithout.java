package lacture14;

public class MissingElementWithout
{
    public static int missingElement(int[] missing)
    {
        int sum = missing.length+1;

        int expectedSum = sum * ( sum + 1 ) / 2;

        int actualTotal = 0;

        for(int i = 0; i< missing.length; i++) actualTotal = actualTotal + missing[i];

        return (expectedSum-actualTotal);
    }

    public static void main(String[] args)
    {
        int [] missing = {1,2,4,5,6};

        System.out.println("Missing Element is: " + missingElement(missing));
    }
}
