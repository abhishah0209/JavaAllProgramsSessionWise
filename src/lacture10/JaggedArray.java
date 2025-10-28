package lacture10;

public class JaggedArray
{
    public static void main(String[] args)
    {
        int [][] jaggedArray = new int[3][]; // Jagged Array means raw has value & column will be blanked
        jaggedArray[0] = new int[2]; // jaggedArray[0] = new int[2]; means first raw will have 2 column
        jaggedArray[1] = new int[3]; // jaggedArray[1] = new int[2]; means second raw will have 3 column
        jaggedArray[2] = new int[5]; // jaggedArray[2] = new int[5]; means third raw will have 5 column

        jaggedArray[0][0] = 10;
        jaggedArray[0][1] = 20;
        jaggedArray[1][0] = 30;
        jaggedArray[1][1] = 40;
        jaggedArray[1][2] = 50;
        jaggedArray[2][0] = 60;
        jaggedArray[2][1] = 70;
        jaggedArray[2][2] = 80;
        jaggedArray[2][3] = 90;
        jaggedArray[2][4] = 100;

        for (int i=0; i<jaggedArray.length ;i++)
        {
            for (int j=0; j<jaggedArray[i].length; j++)
            {
                System.out.print(+jaggedArray[i][j] +" ");
            }
            System.out.println(" ");
        }
    }
}
