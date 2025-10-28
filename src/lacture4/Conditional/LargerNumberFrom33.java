package lacture4.Conditional;

import java.util.Scanner;

public class LargerNumberFrom33
{
    static int Largernumber (int a, int b, int c)
    {
        if(a > b)
        {
            return a;
        }
        else if (b > c )
        {
            return b;
        }
        else
        {
            return c;
        }
    }

    public static void main(String[] args) {
        Scanner sca = new Scanner(System.in);
        System.out.println("Please Enter First Number : ");
        int numb1 = sca.nextInt();

        System.out.println("Please Enter Second Number : ");
        int numb2 = sca.nextInt();

        System.out.println("Please Enter Third Number : ");
        int numb3 = sca.nextInt();

        int LargerNumber = Largernumber(numb1,numb2,numb2);
        System.out.println("Your Larger Number is: " +LargerNumber);

    }
}
