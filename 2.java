class Car extends Vehicle {
    String fuelType;

    // Constructor that initializes all fields including those from Vehicle
    public Car(String brand, String model, int year, String fuelType) {
        super(brand, model, year); // Calls the parent constructor
        this.fuelType = fuelType;
    }

    // Override displayDetails to include fuelType
    @Override
    public void displayDetails() {
        super.displayDetails(); // Calls the parent method to print brand, model, year
        System.out.println("Fuel Type: " + fuelType);
    }
}