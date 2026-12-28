public class Employee {
    private final String name;
    private final String staffId;
    private final double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank.");
        }
        if (staffId == null || staffId.isBlank()) {
            throw new IllegalArgumentException("Staff ID must not be blank.");
        }
        if (monthlySalary < 0) {
            throw new IllegalArgumentException("Monthly salary must not be negative.");
        }

        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s): GHS %.2f",
                staffId, name, getRole(), calculatePay());
    }
}