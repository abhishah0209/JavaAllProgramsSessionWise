package lacture6;

public class ReversNumWithoutMain
{
    public static int ReversNums(int number)
    {
        int revers = 0;
        while (number!= 0)
        {
            int digit = number % 10;
            revers = revers * 10 + digit;
            number = number / 10;
        }
        return revers;
    }
    public static void main(String[] args)
    {
        int result = ReversNumWithoutMain.ReversNums(12345);
        System.out.println("Your Revers Number is: " +result);
    }
}
