package lacture19;

public class StaticKeyword
{
    static int counter;
    static
    {
        counter = 100;
        System.out.println("Static counter called: " + counter); // Count which assign to counter
    }
    static void incrementCounter()
    {
        counter++;
        System.out.println("Update counter counts are: " +counter); // Counter value after updating
    }
}