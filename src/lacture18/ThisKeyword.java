package lacture18;

public class ThisKeyword
{
    //int width;
    String brand;

    ThisKeyword()
    {
        this("AUDI");
    }
    ThisKeyword(String brand)
    {
        this.brand = brand;
    }
    void display()
    {
        System.out.println("Your Brand Name:- "+this.brand);
    }
}