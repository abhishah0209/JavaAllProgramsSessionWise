package lacture19;

final class FinalKeyword
{
    final int employeeID;

    FinalKeyword(int ID)
    {
        employeeID = ID;
    }

    final void displayLimit()
    {
        System.out.println("Your employee ID is: " +employeeID);
    }
}