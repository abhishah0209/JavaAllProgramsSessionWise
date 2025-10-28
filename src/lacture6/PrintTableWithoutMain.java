package lacture6;

public class PrintTableWithoutMain
{
    public static void printTable(int num)
    {
        for( int i = 1; i<=10; i++)
        {
            System.out.println(+num +" * " +i +" = " +(num*i));
        }
    }

    public static void main(String[] args)
    {
        PrintTableWithoutMain.printTable(7);
        System.out.println("");
        // printTable(8); // We can print data in both ways
    }
}
