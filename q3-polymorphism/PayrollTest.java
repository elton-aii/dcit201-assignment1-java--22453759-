public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {

            new Employee("Ama Mensah", "ST001", 5000),

            new HourlyEmployee("Kofi Asare", "ST002",
                    25, 180),

            new CommissionEmployee("John Doe", "ST003",
                    2000, 10000, 0.10),

            new Intern("Akosua Boateng", "ST004")
        };

        System.out.println("===== STAFF PAYROLL SYSTEM =====");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.println("\n===== TOTAL PAYROLL =====");

        System.out.printf("Total Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        System.out.println("\n===== BONUS CALCULATIONS =====");

        System.out.printf("10%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));

        System.out.printf("15%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15));

        System.out.println("\n===== EMPLOYEE DESCRIPTIONS =====");

        for (Employee employee : staff) {
            Payroll.describe(employee);
        }
    }
}
