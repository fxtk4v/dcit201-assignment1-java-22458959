// Kweku Agyemfra Boateng
// 22458959

// Question 2: Inheritance


public class Trotro extends Vehicle{
    private String route;
    private static final double TROTRO_RATE_PER_KM = 0.8;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route){
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    @Override
    public double calculateFare(double km){
        return baseFare + TROTRO_RATE_PER_KM * km;
    }

    @Override
    public String getDetails(){
        return super.getDetails() + "  |  Route: " + route;
    }
    


}