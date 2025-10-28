package lacture7;

public class RightAngledwithout
{
    public static void printright(int sizes)
    {
        for (int i=1; i<=sizes; i++)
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
        RightAngledwithout.printright(5);
    }
}
