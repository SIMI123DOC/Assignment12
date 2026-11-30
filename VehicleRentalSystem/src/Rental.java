public class Rental {

    private Vehicle vehicle;
    private Customer customer;
    private int daysUsed;
    private int lateDays;

    public Rental(Vehicle vehicle,
                  Customer customer,
                  int daysUsed,
                  int lateDays) {

        if (vehicle == null || customer == null) {
            throw new IllegalArgumentException(
                "Vehicle and Customer are required");
        }

        if (daysUsed <= 0 || lateDays < 0) {
            throw new IllegalArgumentException(
                "Invalid rental days");
        }

        this.vehicle = vehicle;
        this.customer = customer;
        this.daysUsed = daysUsed;
        this.lateDays = lateDays;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getDaysUsed() {
        return daysUsed;
    }

    public int getLateDays() {
        return lateDays;
    }
}