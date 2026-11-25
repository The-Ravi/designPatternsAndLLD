package factoryDesignPattern;

public class VehicleFactory {
    

    public Vehicle getVehicle(String vehicle){
        if(vehicle.equalsIgnoreCase("Car")) return new Car();

        else if(vehicle.equalsIgnoreCase("Bike")) return new Bike();

        throw new IllegalArgumentException();
    }
}
