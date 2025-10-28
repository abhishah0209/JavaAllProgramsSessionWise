package lacture6;

public class ReversNum
{
    public static void main(String[] args)
    {
        int number = 123456;
        int revers = 0;

        while(number!=1)
        {
            int digit = number % 10;
            revers = revers * 10 +digit; //
            number = number / 10;

            System.out.println("Revers Number is: " + number);
        }
    }
}
