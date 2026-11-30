public class Customer {

    private String customerName;
    private String phoneNumber;

    public Customer(String customerName, String phoneNumber) {

        if (customerName == null ||
            customerName.trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Customer name cannot be empty");
        }

        if (phoneNumber == null ||
            !phoneNumber.matches("\\d{10}")) {

            throw new IllegalArgumentException(
                "Phone number must contain 10 digits");
        }

        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
}