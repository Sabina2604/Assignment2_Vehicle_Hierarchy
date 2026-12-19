public class ElectricCar extends Car{
    private double batteryCapacity;

    public ElectricCar(String brand, int year, int doors, double batteryCapacity) {
        super(brand, year, doors, "Electric");
        this.batteryCapacity = batteryCapacity;
    }

    @Override
    public void startEngine() {
        System.out.println("Electric motor started");
    }
    @Override
    public void stopEngine() {
        System.out.println("Electric motor stopped");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Battery capacity: "+ batteryCapacity + " kWh");
    }
}
