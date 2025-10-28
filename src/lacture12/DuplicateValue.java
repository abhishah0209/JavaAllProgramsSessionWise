package lacture12;

public class DuplicateValue
{
    public static void main(String[] args)
    {
        int[] duplicate = {1, 5, 2, 4, 1, 5, 20, 2, 17};

        for (int i= 0; i < duplicate.length-1 ; i++)
        {
            for (int j =i+1; j<duplicate.length; j++)
            {
                if(duplicate[i] == duplicate[j])
                {
                    System.out.print(duplicate[i] + " ");
                    break;
                }
            }
        }
    }
}
