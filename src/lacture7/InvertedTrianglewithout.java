package lacture7;

public class InvertedTrianglewithout
{
    public static void printright(int sizes)
    {
        for (int i=sizes; i>=1; i--)
        {
            for (int j=1; j<=i; j++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args)
    {
        InvertedTrianglewithout.printright(5);
    }
}
