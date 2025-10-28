package lacture14;

public class CommonElementWithout
{
    public static void CommonElement(int[] com1 , int [] com2)
    {
        for (int i=0; i<com1.length; i++)
        {
            for (int j=0; j<com2.length; j++)
            {
                if(com1[i] == com2[j])
                {
                    System.out.println(com1[i] + " ");
                }
            }
        }
    }

    public static void main(String[] args)
    {
        int[] com1 = {1, 4, 6, 8, 9};
        int[] com2 = {4, 1, 8, 6, 9, 10};

        CommonElement(com1, com2);
    }
}
