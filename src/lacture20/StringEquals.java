package lacture20;

public class StringEquals
{
    public static void main(String[] args)
    {
        String st1 = "ABHI";
        String st2 = "ABHI";
        String st3 = new String("ABHI");

        System.out.println(st1 == st2); // Both String pool are same
        System.out.println(st1 == st3); // Both String pool are different
        System.out.println(st2 == st1);
        System.out.println(st2 == st3);
        System.out.println(st1.equals(st2));
        System.out.println(st1.equals(st3));
        System.out.println(st2.equals(st3));
        System.out.println(st3.equals(st1));
        System.out.println(st1.equals(st1));
    }
}
