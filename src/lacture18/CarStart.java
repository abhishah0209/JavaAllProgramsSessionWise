package lacture18;

class CarStart implements VehicleInterface
{
    public int tires()
    {
        return 4;
    }
    public String start()
    {
        System.out.println("Car Starts with ignition");
        return "Car Starts with ignition";
    }
}