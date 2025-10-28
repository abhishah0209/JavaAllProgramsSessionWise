package lacture18;

public class InterfacePrint
{
    public static void main(String[] args)
    {
        VehicleInterface car = new CarStart();
        System.out.println("Car Tires are: " + car.tires());
        car.start();

        VehicleInterface bike = new BikeStart();
        System.out.println("Bike Tires are: " +bike.tires());
        bike.start();
    }
}