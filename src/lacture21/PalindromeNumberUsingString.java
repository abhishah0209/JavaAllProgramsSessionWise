package lacture21;
public class PalindromeNumberUsingString
{
    public static void main(String[] args) {
        String str = "ABHI";
        boolean isPalindrome = true;
        System.out.println(str);
        // Loop from both ends towards the center
        for (int i = 0; i < str.length() / 2; i++) {
            if (str.charAt(i) != str.charAt(str.length() - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }
        // Output result
        if (isPalindrome) {
            System.out.println("It's a palindrome!");
        } else {
            System.out.println("Not a palindrome.");
        }
    }
}