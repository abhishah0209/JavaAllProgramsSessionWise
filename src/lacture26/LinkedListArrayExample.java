package lacture26;

import java.util.LinkedList;

public class LinkedListArrayExample
{
    public static void main(String[] args) {
        LinkedList<String> fruits = new LinkedList<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add("Orange");
        System.out.println("Initial list: " + fruits);

        fruits.add(2, "Pineapple");
        System.out.println("After adding at index 2: " + fruits);

        fruits.addFirst("Strawberry");
        fruits.addLast("Grapes");
        System.out.println("After addFirst and addLast: " + fruits);

        System.out.println("Element at index 3: " + fruits.get(3));

        System.out.println("First: " + fruits.getFirst());
        System.out.println("Last: " + fruits.getLast());

        fruits.remove("Banana");
        System.out.println("After removing Banana: " + fruits);

        fruits.remove(2);
        System.out.println("After removing at index 2: " + fruits);

        System.out.println("Contains Mango? " + fruits.contains("Mango"));

        fruits.set(1, "Kiwi");
        System.out.println("After setting index 1 to Kiwi: " + fruits);

        System.out.println("Size of list: " + fruits.size());
    }
}