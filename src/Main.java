public class Main {
    public static void main(String[] args){
        Car car1 = new Car("Toyota", 2023, 4,"Petrol");
        Motorcycle motorcycle1 = new Motorcycle("Kawasaki", 2022, true);
        Truck truck1 = new Truck("MAN", 2020, 15.5, 4 );

        Driver driver1 = new Driver("Amir", "A12345");
        Driver driver2 = new Driver("Ali", "B67890");

        //car1.setDriver(driver1);
        //motorcycle1.setDriver(driver1);
        //truck1.setDriver(driver2);

        Vehicle[] vehicles = {car1, motorcycle1 , truck1};

        for(Vehicle vehicle : vehicles){
            vehicle.startEngine() ;
            vehicle.displayInfo();
            vehicle.displayDriver();
            vehicle.stopEngine();
            System.out.println();
        }
    }
}
