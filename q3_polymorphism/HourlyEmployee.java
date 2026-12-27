// Kweku Agyemfra Boateng
// 22458959

// Q3: Polymorphism



public class HourlyEmployee extends Employee{
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked){
        super(name, staffId, hoursWorked);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked(){
        return hoursWorked;
    }

    @Override
    public double calculatePay(){
        if(hoursWorked <= 160){
            return hourlyRate * hoursWorked;
        }

        else{
            return 1.5 * (hourlyRate * hoursWorked);
        }
    }

    @Override
    public String getRole(){
        return "Hourly";
    }
}
