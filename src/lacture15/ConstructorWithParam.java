package lacture15;

public class ConstructorWithParam
{
    String name;
    String pass;
    ConstructorWithParam(String userName , String password)
    {
        name = userName;
        pass = password;
    }
    void printCredentials()
    {
        System.out.println("Your User Name is: " +name);
        System.out.println("Your Password is: " +pass);
    }
}
