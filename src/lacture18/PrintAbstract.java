package lacture18;

public class PrintAbstract
{
    public static void main(String[] args)
    {
        VehicleAbstract vel = new TwoVehicle();
        VehicleAbstract vel1 = new FourVehicle();

        vel.BrandName();
        vel.displayBrand();
        vel1.BrandName();
        vel1.displayBrand();
    }
}
