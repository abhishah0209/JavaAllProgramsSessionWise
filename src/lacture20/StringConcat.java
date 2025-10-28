package lacture20;

public class StringConcat
{
    public static void main(String[] args)
    {
        String name = "Abhi";
        name.concat("Shah");

        System.out.println("Your First Name is: "+name);
        String fullname = name.concat(" Shah");
        System.out.println("Your Fulle Name is: "+fullname);
    }
}
