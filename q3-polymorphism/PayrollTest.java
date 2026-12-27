// Name: FREDERICK KWAKU BOADU| Student ID: 22487326 | Question 3: Polymorphism
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Abena Osei", "STF-001", 4500.00),
            new HourlyEmployee("Kojo Mensah", "STF-002", 25.00, 172.0),
            new CommissionEmployee("Efua Asante", "STF-003", 2000.00, 30000.00, 0.08),
            new Intern("Yaw Boateng", "INT-004")
        };

        System.out.println("=== Department Staff Payroll ===");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Monthly Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("\n=== Bonus Calculations (for " + staff[0].getName() + ") ===");
        System.out.printf("Default 10%% Bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom 15%% Bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15.0));

        System.out.println("\n=== Staff Descriptions ===");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}