package lacture5.Loop;

public class Break
{
    public static void main(String[] args)
    {
        for ( int i =0; i <=5 ; i++ )
        {
            System.out.println("Your Last compile number is: " +i);
            if(i == 3)
            break;
        }
    }
}
