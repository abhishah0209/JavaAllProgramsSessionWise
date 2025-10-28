package lacture26;

import java.util.HashSet;
import java.util.Set;

public class SetExample
{
    public static void main(String[] args) {
//        HashSet<String> hashSet = new HashSet();
//        hashSet.add("A");
//        hashSet.add("B");
//        hashSet.add("C");
//        hashSet.add("A");
//        System.out.println(hashSet.contains("B"));
//        System.out.println(hashSet.size());
//        System.out.println(hashSet);
        Set<Object> set = new HashSet<>();
        set.add("A"); set.add("B"); set.add("C");

        System.out.println("List one: " +set);

        Set<Object> set1 = new HashSet<>();
        set1.add("D"); set1.add("B"); set1.add("E");

        System.out.println("List second: " +set1);

        Set<Object> set2 = new HashSet<>(set);
        set2.retainAll(set1);

        System.out.println("Final List: " +set2);

    }
}
