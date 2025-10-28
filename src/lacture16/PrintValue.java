package lacture16;

public class PrintValue
{
    public static void main(String[] args)
    {
        RegistrationPage registration = new RegistrationPage();
        registration.employee(1234);
        registration.fname("Abhi");
        registration.lname("Shah");

        registration.print();
        //registration.pageDetails();
    }
}