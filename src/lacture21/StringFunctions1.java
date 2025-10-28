package lacture21;

import java.util.Locale;

public class StringFunctions1
{
    public static void main(String[] args) {
        String str1 = "ABHI";
        String str2 = " SHAH";

        System.out.println(str1+str2);
        System.out.println(str1+10);
        System.out.println(str1+10+20);
        System.out.println(10+30+str1+str2);
        System.out.println(30/10+str1);
        System.out.println(str1+20/10);
        System.out.println(str1+20*10);
        System.out.println(10+20-30);
        //System.out.println(str1+20-10);
        String abhi = "ABHI".concat("SHAH");
        System.out.println(abhi);
        String date = String.join("/","02","09","1996");
        System.out.println(date);

        String name = "Yelowsofts PVTts LTD";
        System.out.println(name.replace("ts","Peerbits"));
        System.out.println(name.replaceAll("ts","Peerbits"));
        System.out.println(name.replaceFirst("ts","ts"));
        System.out.println(name.indexOf("e"));
        System.out.println(name.lastIndexOf("t"));
        System.out.println(name.charAt(11));
        System.out.println(name.contains("low"));
        System.out.println(name.startsWith("Yel"));
        System.out.println(name.endsWith("ts"));
        System.out.println(name.toUpperCase(Locale.ROOT));
        System.out.println(name.toLowerCase(Locale.ROOT));
        System.out.println(name.toCharArray());
        System.out.println(String.valueOf(12));
    }
}
