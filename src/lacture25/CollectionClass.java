package lacture25;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionClass
{
    public static void main(String[] args) {
        List<Integer> num = new ArrayList<>();
        num.add(20);
        num.add(11);
        num.add(29);
        num.add(25);
        num.add(35);
        num.add(59);
        num.add(2);

        System.out.println("Number before sorting: " +num);
        Collections.sort(num);
        System.out.println("Number after sorting: " +num);
        System.out.println("Find the Min Number: " +Collections.min(num));
        System.out.println("Find the Max Number: " +Collections.max(num));
        Collections.reverse(num);
        System.out.println("Reverse Number: " +num);
    }
}
