package lacture16;

public class RegistrationPage extends BaseData
{
    int employeeID;
    String firstName;
    String lastName;

    void employee( int number)
    {
        employeeID = number;
    }
    void fname(String fname)
    {
        firstName = fname;
    }
    void lname(String lname)
    {
        lastName = lname;
    }
    void print()
    {
        System.out.println("Employee ID :" + employeeID);
        System.out.println("First Name : " +firstName);
        System.out.println("Last Name : " +lastName);
    }
}