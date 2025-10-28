package lacture18;

public class EmployeeData extends SuperKeyword
{
    int employeeID = 201;

    EmployeeData()
    {
        super(); // Using this super keyword we can call parent class Constructor
        //System.out.println("We have called Constructor using same class name");
    }

    void display()
    {
        // Data will be fetched from this class.
        System.out.println("New Employee ID is: " +employeeID);
        // Data will be fetched from parent class.
        System.out.println("Old Employee ID is: " +super.employeeID);
    }

    void show()
    {
        super.display(); // Data will be fetched from Parent Class
    }
}