package lacture11;

public class LinearSearchWithoutMain
{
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

    public static void main(String[] args)
    {
        int [] number = {10,20,30,40,55};
        int element = 55;

        linearSearch(number,element);
    }
}
