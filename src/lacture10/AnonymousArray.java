package lacture10;

public class AnonymousArray
{
    public static void anonymousArray(int[] array)
    {
        for (int i : array)
        {
            System.out.println(i);
        }
    }
    public static void anonymous2DArray(int [][] array2D)
    {
        for(int i=0; i<array2D.length;i++)
        {
            for (int j=0; j<array2D[i].length;j++)
            {
                System.out.print(array2D[i][j] + " ");
            }
            System.out.println(" ");
        }
    }
    public static void main(String[] args)
    {
        anonymousArray(new int[]{101,202,303});
        anonymous2DArray(new int[][]{{101,202,303},{404,505,606}});
    }
}