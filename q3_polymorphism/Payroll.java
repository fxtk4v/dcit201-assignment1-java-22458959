// Kweku Agyemfra Boateng
// 22458959

// Q3: Polymorphism


public class Payroll {

    public static double totalPayroll(Employee[] staff){
        double total = 0;
        for(Employee s : staff){
            total += s.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e){
        return 10.0/100 * e.calculatePay();
    }

    public static double calculateBonus(Employee e, double percent){
        return percent/100 * e.calculatePay();
    }

    public static String describe(Employee e){
        if(e instanceof HourlyEmployee h){
            return e.getName() + "'s Hours Worked: " + h.getHoursWorked();
        }
        else if(e instanceof CommissionEmployee c){
            return e.getName() + "'s Total Sales: " + c.getTotalSales();
        }
        else{
            return e.getName() + "'s on a fixed amount.";
        }
    }
}
