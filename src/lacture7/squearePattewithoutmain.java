package lacture7;

public class squearePattewithoutmain
{
    public static void patter(int size)
    {
        for (int i=1; i<=size; i++)
        {
            for (int j=1; j<=size; j++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args)
    {
        squearePattewithoutmain.patter(5);
    }
}
