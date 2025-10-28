package lacture9;

public class DeleteArray
{
    public static void main(String[] args)
    {
        int[] employeeID = {101,202,303};

        for (int i=0; i<employeeID.length - 1; i++)
        {
            employeeID[i] = employeeID[i+1];
            System.out.println("Employee ID " + i + " array count is " +employeeID[i]);
        }
        /*for (int i=0; i<employeeID.length-1;i++)
        {
            System.out.println("Employee ID " + i + " array count is " +employeeID[i]);
        }*/
    }
}