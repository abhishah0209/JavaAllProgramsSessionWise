package lacture12;

public class DuplicateValueWithout
{
    public static void duplicateValue(int [] duplicate)
    {
        for (int i= 0; i < duplicate.length-1 ; i++)
        {
            for (int j =i+1; j<duplicate.length; j++)
            {
                if(duplicate[i] == duplicate[j])
                {
                    System.out.println( "Duplicate Values are: " +duplicate[i] + " ");
                    break;
                }
            }
        }
    }
    public static void main(String[] args)
    {
        int[] duplicateVal = {1, 5, 2, 4, 1, 5, 20, 2, 17};
        duplicateValue(duplicateVal);
    }
}
