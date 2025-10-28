package lacture21;

public class StringFunctions
{
    private static final Object lock = new Object();
    public static void main(String[] args) throws InterruptedException {
        String str = "ABHI";
        String str1 = "ABHI";
        String str6 = "abhi";
        boolean str2 = str.equals(str1);
        boolean str5 = str.equalsIgnoreCase(str6);
        System.out.println("Using Equals Result is: " +str2);
        System.out.println("Using Equal Ignore Case Result is: " +str5);

        String st3 = str.toString();
        System.out.println(st3);

        int len = st3.length();
        System.out.println(len);

        synchronized (lock) {
            lock.wait(1000);
            System.out.println("Hello");
        }
        String str4 = "";
        if (str4.isEmpty()){
            System.out.println("String is empty");
        }
        else {
            System.out.println("String is not emplty");
        }

        String trim = "  ABHI  SHAH   ";
        System.out.println(trim.trim());
    }
}
