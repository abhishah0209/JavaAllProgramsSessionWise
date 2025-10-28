package lacture20;

import java.sql.SQLOutput;

public class StringPart1
{
    public static void main(String[] args)
    {
        // Ways to Create Strings
        char[] str = {'A', 'B', 'H', 'I'};  // Called Character Array
        String str1 = new String(str);
        System.out.println("Your Character Array is: " +str1);

        String str2 = new String("SHAH"); // Called String Keyword
        System.out.println("Your Keyword value is: " +str2);

        String str3 = "ABHI SHAH"; // Called String Literals
        System.out.println("String Literal value is: "+str3);

        // String Constant Pool

        String st1 = "ABHI";
        String st2 = "ABHI";

        System.out.println("Java heap Memory result is: " + (st1 == st2));
        // It will check in the same String Pool, so result will be true.
        String st3 = new String("ABhI");
        System.out.println("Java heap Memory result is: " + (st1 == st3));
        // It will check with new String, so result will be false.
    }
}