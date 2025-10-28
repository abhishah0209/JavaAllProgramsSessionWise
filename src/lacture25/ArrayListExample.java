package lacture25;

import java.util.ArrayList;

public class ArrayListExample
{
    public static void main(String[] args) {
        // Create Array List
        ArrayList<String> friends = new ArrayList<>();
        // Add data using Add
        friends.add("ABHI");
        friends.add("Ronak");
        System.out.println(friends);
        // Add additional data and previous data using Add all
        ArrayList<String> friend = new ArrayList<>();
        friend.add("Naresh");
        friend.addAll(friends);
        System.out.println(friend);
        // Remove Data
        friends.remove("ABHI");
        System.out.println(friends);
        // Remove All
        friend.removeAll(friends);
        System.out.println(friend);
        System.out.println(friend.contains("ABHI"));
        // Checked Size
        System.out.println(friends.size());
    }
}