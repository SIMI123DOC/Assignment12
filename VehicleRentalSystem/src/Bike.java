public class Bike extends Vehicle {

    private boolean helmetIncluded;

    public Bike(String registrationNumber,
                boolean helmetIncluded) {

        super(registrationNumber, VehicleType.BIKE);

        this.helmetIncluded = helmetIncluded;
    }

    public boolean isHelmetIncluded() {
        return helmetIncluded;
    }

    @Override
    public double lateFee(int days) {
        return days * 100;
    }
}