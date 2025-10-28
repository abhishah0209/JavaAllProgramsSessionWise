package lacture15;

public class TypesOfMethod
{
    public void yelowsoft() // Without Parameters / without Static / Without Return
    {
        System.out.println("Welcome to Yelowsoft!");
    }
    public static void companyName() // with Static /  Without Parameters / Without Return
    {
        System.out.println("My Company Name is Yelowsoft");
    }
    public void displayUser(String name, int age) //Non-static, With parameter, No return
    {
        System.out.println("User Name: " + name);
        System.out.println("My Age: " +age);
    }
    public int mul() // Non-Static, Without parameter, with return
    {
        int d = 10;
        int e = 20;
        int f = d*e;
        System.out.println("Final Multiplication is: " + f);
        return f;
    }
    public int sum(int a , int b) // Non-Static, with parameter, with return
    {
        int c = a+b;
        System.out.println("Total Sum is:" + c);
        return c;
    }
    public static void cityName(String city)  // With Static, with Parameter, without Return
    {
        System.out.println("My Current Location is : " + city);
    }
    public static int sub(int a , int b) // With Static, With Parameter , with Return
    {
        int c = a - b;
        System.out.println("After Subtraction final value is: " +c);
        return c;
    }
    public static void main(String[] args)
    {
        TypesOfMethod obj = new TypesOfMethod(); // Create object for non-static method
        // For Static call directly into main method

        obj.yelowsoft();
        obj.displayUser("Abhi Shah" , 29);
        obj.sum(10,20);
        companyName();
        obj.mul();
        cityName("Gandhinagar,Gujrat");
        sub(30,12);
    }
}
