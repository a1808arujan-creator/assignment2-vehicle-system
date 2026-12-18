
public class Main {

    public static void main(String[] args) {

        Driver driver1 = new Driver("Aruzhan", "DL001");
        Driver driver2 = new Driver("Alex", "DL002");

        Car car = new Car("Toyota", 2023, 4, "Petrol");

        Motorcycle motorcycle = new Motorcycle(
                "Honda", 2022, false);

        Truck truck = new Truck(
                "Volvo", 2024, 15.5, 6);

        car.setDriver(driver1);
        motorcycle.setDriver(driver1);
        truck.setDriver(driver2);

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle vehicle : vehicles) {

            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.displayAssignedDriver();
            vehicle.stopEngine();

            System.out.println("--------------------");
        }
    }
}
