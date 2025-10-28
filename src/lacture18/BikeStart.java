package lacture18;

class BikeStart implements VehicleInterface
{
    public int tires()
    {
        return 2;
    }
    public String start()
    {
        System.out.println("Bike Starts with Kick");
        return "bike Starts with Kick";
    }
}