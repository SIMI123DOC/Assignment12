public class RentalPrinter {

    public void printReceipt(Rental rental, double total) {

        System.out.println("===== VEHICLE RENTAL RECEIPT =====");

        System.out.println("Customer Name: " +
            rental.getCustomer().getCustomerName());

        System.out.println("Phone Number: " +
            rental.getCustomer().getPhoneNumber());

        System.out.println("Vehicle Type: " +
            rental.getVehicle().getVehicleType());

        System.out.println("Registration Number: " +
            rental.getVehicle().getRegistrationNumber());

        System.out.println("Days Used: " +
            rental.getDaysUsed());

        System.out.println("Late Days: " +
            rental.getLateDays());

        System.out.println("Total Amount: Rs." + total);

        System.out.println("==================================");
    }
}