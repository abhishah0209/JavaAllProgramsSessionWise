package lacture6;

public class palinromNumberwithoutmain
{
    public static int palin(int num)
    {
        int temp = num;
        int revers = 0;

        while (temp != 0)
        {
            int digit = temp % 10;
            revers = revers * 10 +digit; //
            temp = temp / 10;
        }
        if (revers == num)
        {
            System.out.println("Your Number " +num +" is Palindrom Number");
        }
        else
        {
            System.out.println("Your Number " +num +" is not Palindrom Number");
        }
        return revers;
    }
    public static void main(String[] args)
    {
        int vari = palinromNumberwithoutmain.palin(121);
        System.out.println("Your Number is " +vari);
    }
}
