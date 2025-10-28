package lacture7;

public class primeNumber
{
    public static void main(String[] args)
    {
        int number = 9;  // You can change this to any number
        boolean isPrime = true;

        for (int i=2; i<=number; i++)
        {
            if(number % i == 0)
            {
                isPrime = false;
                break;
            }
        }
        if (isPrime) {
            System.out.println(number + " is a Prime Number.");
        } else {
            System.out.println(number + " is not a Prime Number.");
        }
    }
}
