package lacture3;

public class NonStatic
{
    public void showMessage()
    {
        System.out.println("It's Wednesday");
    }

    public static void main(String[] args)
    {
        NonStatic obj = new NonStatic();
        obj.showMessage();
    }
}
