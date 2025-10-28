package lacture9;

public class ForEachLoopArray
{
    public static void main(String[] args)
    {
        String[] employeeName = {"Abhi","Ronak", "Naresh"};
        int employeeID = 0;
        for ( String indexID : employeeName )
        {
            //System.out.println("Your Array Number is: " +indexID);
            System.out.println("Employee Name is: " +indexID +" & Employee Index ID is: " +employeeID);
            employeeID++;
        }
    }
}
