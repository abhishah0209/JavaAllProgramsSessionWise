package lacture16;

public class BaseData
{
    int employeeid;
    String firstName;
    String lastName;

    void pageDetails()
    {
        System.out.println("Employee ID" + employeeid);
        System.out.println("First Name" +firstName);
        System.out.println("Last Name" +lastName);
    }
}