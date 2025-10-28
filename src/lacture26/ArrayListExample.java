package lacture26;
import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListExample
{
    public static void main(String[] args) {
        ArrayList<Object> arrayList = new ArrayList<>();
        arrayList.add("ABHI");
        arrayList.add(29);
        arrayList.add(true);
        arrayList.add(80000.29f);
        arrayList.add(1,"Shah");
        //arrayList.set(1,29);
        arrayList.remove("ABHI");
        arrayList.remove(2);
        System.out.println(arrayList.contains("Shah"));
        System.out.println("Array size is :" + arrayList.size());
        System.out.println(arrayList.isEmpty());
        for (int i=0; i<arrayList.size();i++)
        {
            System.out.println(arrayList.get(i));
        }
//        for(Object array : arrayList)
//        {
//            System.out.println(array);
//        }
//        Iterator<Object> obj = arrayList.iterator();
//        while (obj.hasNext())
//        {
//            System.out.println(obj.next());
//        }
    }
}