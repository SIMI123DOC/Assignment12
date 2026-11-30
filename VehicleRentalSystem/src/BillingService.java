public class BillingService {

    public double calculateAmount(Rental rental) {

        Vehicle vehicle = rental.getVehicle();

        double rentalAmount =
            vehicle.getDailyRate() * rental.getDaysUsed();

        double lateAmount =
            vehicle.lateFee(rental.getLateDays());

        double insuranceAmount = 0;

        if (vehicle instanceof Insurable) {

            Insurable insurable = (Insurable) vehicle;

            insuranceAmount =
                insurable.calculateInsurance(rental.getDaysUsed());
        }

        return rentalAmount + lateAmount + insuranceAmount;
    }
}