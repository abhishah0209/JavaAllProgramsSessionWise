package lacture23;

public class TryCatchFinally
{
    public static void main(String[] args) {
//        try{
//            int[] employeeId = {101,202,303};
//            System.out.println(employeeId[5]);
//        }
//        catch (Exception e)
//        {
//            e.printStackTrace();
//        }
//        finally {
//            System.out.println("Finally keyword will run even after failure of try block");
//        }
//        int[] employeeId = {101,202,303};
//        System.out.println(employeeId[5]);
//        System.out.println("This code will not execute");
        try
        {
            int[] employeeId = {101,202,303};
            System.out.println(employeeId[5]);
        }
        catch (Exception e)
        {
            e.printStackTrace();
            System.out.println(e.getMessage());
            System.out.println(e.toString());
        }
    }
}