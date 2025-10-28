package lacture10;

public class BothArray
{
    public static void print1DArray(int[] array)
    {
        for (int array1DD : array)
        {
            System.out.println(array1DD);
        }
    }
    public static void print2DArray(int[][] multipleArray)
    {
        for (int i=0; i<multipleArray.length;i++)
        {
            for (int j=0; j<multipleArray[i].length;j++)
            {
                System.out.print(multipleArray[i][j] + " ");
            }
            System.out.println(" ");
        }
    }
    public static void main(String[] args)
    {
        int[] array1D = {101,202,303};
        print1DArray(array1D);

        int[][] array2D = {{101,202,303},{404,505,606}};
        print2DArray(array2D);
    }
}