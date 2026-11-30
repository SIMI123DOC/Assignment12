public abstract class Vehicle {

    private String registrationNumber;
    private VehicleType vehicleType;

    public Vehicle(String registrationNumber,
                   VehicleType vehicleType) {

        if (registrationNumber == null ||
            registrationNumber.trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Registration number cannot be empty");
        }

        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public double getDailyRate() {
        return vehicleType.getDailyRate();
    }

    // Each child class provides its own late fee
    public abstract double lateFee(int days);
}