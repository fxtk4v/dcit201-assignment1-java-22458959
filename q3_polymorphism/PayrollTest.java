// Kweku Agyemfra Boateng
// 22458959

// Q3: Polymorphism


public class PayrollTest {
    public static void main(String[] args){
        HourlyEmployee hourly_ama = new HourlyEmployee("Ama", "00015H", 35, 7);

        CommissionEmployee commission_philip = new CommissionEmployee("Philip", "00022C", 1500, 28, 12);

        Intern intern_rahim = new Intern("Rahim", "00097I");

        Employee[] employees = new Employee[3];
        Employee[] employees2 = {hourly_ama, commission_philip, intern_rahim};

        for(Employee e : employees2){
            System.out.println(e.toString());
        }

        System.out.println("Total Payroll: " + Payroll.totalPayroll(employees2));

        System.out.println("Bonus for " + intern_rahim.getName() + ": "+ Payroll.calculateBonus(intern_rahim));

        System.out.println("35% Bonus for " + intern_rahim.getName() + ": " + Payroll.calculateBonus(intern_rahim, 35));

        for(Employee e : employees2){
            System.out.println(Payroll.describe(e));
        }



    }
}