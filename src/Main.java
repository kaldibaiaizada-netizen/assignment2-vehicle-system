public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2022, 4, "Hybrid");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2021, false);
        Truck truck = new Truck("Volvo", 2023, 18.5, 3);

        Driver sharedDriver = new Driver("Aizada Kaldibai", "KZ-482910");
        Driver secondDriver = new Driver("Daniyar Nurpeisov", "KZ-910342");

        // Aggregation: sharedDriver is assigned to multiple vehicles
        car.assignDriver(sharedDriver);
        truck.assignDriver(sharedDriver);
        motorcycle.assignDriver(secondDriver);

        Vehicle[] vehicles = { car, motorcycle, truck };

        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            vehicle.displayDriverInfo();
            System.out.println("----------------------------------------");
        }
    }
}
