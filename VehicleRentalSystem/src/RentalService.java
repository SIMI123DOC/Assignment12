public class RentalService {

    public Rental createRental(Vehicle vehicle,
                               Customer customer,
                               int days,
                               int lateDays) {

        return new Rental(vehicle, customer, days, lateDays);
    }
}