package lacture21;

public class ArrayString
{
    public static void main(String[] args) {
        String[] name = {"Abhi", "Ronak", "Naresh"};
        String search = "Abhi"; // String to find
        boolean found = false;

        for (String fruit : name) {
            if (fruit.equals(search)) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println(search + " found in the array of String.");
        } else {
            System.out.println(search + " not found in the array of String.");
        }
    }
}