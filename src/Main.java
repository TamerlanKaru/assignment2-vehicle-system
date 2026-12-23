public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle bike = new Motorcycle("Honda", 2021, false);
        Truck truck = new Truck("Volvo", 2020, 18.5, 3);

        Driver driver1 = new Driver("Alikhan", "KZ-12345");
        Driver driver2 = new Driver("Daniyar", "KZ-67890");

        car.setDriver(driver1);
        bike.setDriver(driver1);
        truck.setDriver(driver2);

        Vehicle[] vehicles = {car, bike, truck};

        for (int i = 0; i < vehicles.length; i++) {
            Vehicle v = vehicles[i];
            if (v == null) {
                continue;
            }

            System.out.println("--- Vehicle " + (i + 1) + " ---");
            v.startEngine();
            v.displayInfo();
            v.stopEngine();

            if (v.getDriver() != null) {
                v.getDriver().displayDriverInfo();
            } else {
                System.out.println("Driver: not assigned");
            }
            System.out.println();
        }
    }
}