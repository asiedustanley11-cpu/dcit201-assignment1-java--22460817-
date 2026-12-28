public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Ama Mensah", "STF-001", 4500.0),
                new HourlyEmployee("Kwame Boateng", "STF-002", 25.0, 175.0),
                new CommissionEmployee("Akosua Owusu", "STF-003", 2000.0, 15000.0, 0.08),
                new Intern("Kojo Appiah", "STF-004")
        };

        System.out.println("=== Staff List ===");
        for (Employee e : staff) {
            System.out.println(e);
        }

        double total = Payroll.totalPayroll(staff);
        System.out.printf("%nTotal Payroll: GHS %.2f%n", total);

        Employee sample = staff[2]; // Akosua Owusu (CommissionEmployee)
        System.out.printf("Bonus (default 10%%) for %s: GHS %.2f%n",
                sample.getName(), Payroll.calculateBonus(sample));
        System.out.printf("Bonus (custom 15%%) for %s: GHS %.2f%n",
                sample.getName(), Payroll.calculateBonus(sample, 15.0));

        System.out.println("\n=== Descriptions ===");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}