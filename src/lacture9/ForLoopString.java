package lacture9;

public class ForLoopString
{
    public static void main(String[] args)
    {
        String[] employeeName = {"Abhi","Ronak", "Naresh"};
        for(int i=0; i<employeeName.length; i++)
        {
            //System.out.println("Employee Index ID is " +i +" & Employee ID is" +employeeName[i]);
            System.out.println("Employee Name is " +employeeName[i] + " & Employee Index ID is: " +i);
        }
    }
}
