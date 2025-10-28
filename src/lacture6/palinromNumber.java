package lacture6;

public class palinromNumber
{
    public static void main(String[] args)
    {
        int number = 121;
        int temp = number;
        int revers = 0;

        while(temp!=0)
        {
            int digit = temp % 10;
            revers = revers * 10 +digit; //
            temp = temp / 10;
        }
        if (revers == number)
        {
            System.out.println("Your Number " +number +" is Palindrom Number");
        }
        else
        {
            System.out.println("Your Number " +number +" is not Palindrom Number");
        }
    }
}
