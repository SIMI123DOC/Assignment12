public class Main {

    public static void main(String[] args) {

        // Step 1: Create Customer object
        Customer customer =
                new Customer("Simi", "9876543210");

        // Step 2: Create Car object
        Car car = new Car("TN74AB1234", 5);

        // Step 3: Create Bike object
        Bike bike = new Bike("TN74CD5678", true);

        // Step 4: Create Van object
        Van van = new Van("TN74EF9012", 1000);

        // Step 5: Create RentalService object
        RentalService rentalService = new RentalService();

        // Step 6: Create BillingService object
        BillingService billingService = new BillingService();

        // Step 7: Create RentalPrinter object
        RentalPrinter printer = new RentalPrinter();

        // Step 8: Create rental for Car
        Rental carRental = rentalService.createRental(
                car, customer, 3, 1);

        // Step 9: Calculate Car rental amount
        double carAmount =
                billingService.calculateAmount(carRental);

        // Step 10: Print Car receipt
        printer.printReceipt(carRental, carAmount);


        // Step 11: Create rental for Bike
        Rental bikeRental = rentalService.createRental(
                bike, customer, 2, 1);

        // Step 12: Calculate Bike rental amount
        double bikeAmount =
                billingService.calculateAmount(bikeRental);

        // Step 13: Print Bike receipt
        printer.printReceipt(bikeRental, bikeAmount);


        // Step 14: Create rental for Van
        Rental vanRental = rentalService.createRental(
                van, customer, 2, 1);

        // Step 15: Calculate Van rental amount
        double vanAmount =
                billingService.calculateAmount(vanRental);

        // Step 16: Print Van receipt
        printer.printReceipt(vanRental, vanAmount);
    }
}