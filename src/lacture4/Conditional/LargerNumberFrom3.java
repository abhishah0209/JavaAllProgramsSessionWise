package lacture4.Conditional;

public class LargerNumberFrom3
{
    public static void main(String[] args) {
        int a= 100, b =20, c=30;
        if (a>b) // It will check condition that B is larger then A, if yes, then rest code will not check.
        {
            System.out.println("Your Larger Number is: "+a);
        } else if (b>c) // We can use this condition to check login scenarios with different ways.
        {
            System.out.println("Your Larger Number is: "+b);
        }
        else
        {
            System.out.println("Your Larger Number is: "+c);
        }
    }
}
