package lacture17;

public class PolymorphismExample
{
    public int sum(int a, int b)
    {
        return a+b;
    }
    public int sum(int a, int b, int c)
    {
        return a+b+c;
    }
    void employee(String name, int ID)
    {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + ID);
    }
    public static void main(String[] args)
    {
        PolymorphismExample POL = new PolymorphismExample();
        int sum = POL.sum(10,20);
        int sumMul = POL.sum(30,60,90);
        POL.employee("ABHI SHAH", 101);

        System.out.println("Total Value is: " +sum);
        System.out.println("Total Value is: " +sumMul);
    }
}
