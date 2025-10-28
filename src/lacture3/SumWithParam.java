package lacture3;

public class SumWithParam
{
    int a;
    int b;

    int sumToNumber(int a , int b)
    {
        int c = a+b;
        System.out.println("Sum of Two number:-"+ " " +c);
        return c;
    }
    public static void main(String [] sum)
    {
        SumWithParam obj = new SumWithParam();
        obj.sumToNumber(25,6);
    }
}
