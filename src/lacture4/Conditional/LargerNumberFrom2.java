package lacture4.Conditional;

public class LargerNumberFrom2
{
    void large()
    {
        int a = 10, b = 20;
        if (a > b)
        {
            System.out.println("Larger Number is: " + a);
        }
        else
        {
            System.out.println("Larger Number is: " + b);
        }
    }
    public static void main(String[] args)
    {
        LargerNumberFrom2 thu = new LargerNumberFrom2();
        thu.large();
    }
}
