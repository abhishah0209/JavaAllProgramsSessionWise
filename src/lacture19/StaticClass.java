package lacture19;

public class StaticClass
{
    public static void main(String[] args)
    {
        StaticKeyword.incrementCounter();
        System.out.println("Final Counter is:" +StaticKeyword.counter);
    }
}