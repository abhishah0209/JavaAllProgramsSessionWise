package lacture23;

import java.io.IOException;

public class ThrowThrows
{
    public static void main(String[] args) {
        int age = 15;
        if(age < 18)
        {
            throw new ArithmeticException("Access denied - You must be 18 or older.");
        }
        else {
            System.out.println("Congratulations, You got the access");
        }


    }
}
