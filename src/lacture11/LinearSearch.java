package lacture11;

public class LinearSearch
{
    public static void main(String[] args)
    {
        String[] employeeName = {"Abhi", "Ronak" , "Parth", "Mayank"};
        String name = "Parth";
        int index = -1;

        for (int i=0; i<employeeName.length;i++)
        {
            if(employeeName[i] == name)
            {
                index = i;
            }
        }
        System.out.println("Find the Index Number: " +index);
    }
}
