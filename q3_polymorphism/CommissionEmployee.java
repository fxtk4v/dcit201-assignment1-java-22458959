// Kweku Agyemfra Boateng
// 22458959

// Q3: Polymorphism



public class CommissionEmployee extends Employee{
    private double baseSalary;
    private int totalSales;
    private double commissionRate;

    public CommissionEmployee(String name, String staffId, double baseSalary, int totalSales, double commissionRate){
        super(name, staffId, baseSalary);
        this.totalSales = totalSales;
        this.commissionRate = commissionRate;
    }

    public int getTotalSales(){
        return totalSales;
    }

    @Override
    public double calculatePay(){
        return super.calculatePay() + (totalSales * commissionRate);
    }

    @Override
    public String getRole(){
        return "Commission";
    }

}
