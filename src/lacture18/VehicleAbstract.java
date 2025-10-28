package lacture18;

public abstract class VehicleAbstract {
    String brand;

    VehicleAbstract(String brand)
    {
        this.brand = brand;
    }
    abstract void BrandName();
    void displayBrand()
    {
        System.out.println("Your Brand Name is: " +brand);
        System.out.println();
    }
}