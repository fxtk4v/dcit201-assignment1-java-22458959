// Kweku Agyemfra Boateng
// 22458959

// Question 2: Inheritance

public class VipBus extends IntercityBus{
    private boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi){
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km){
        return 1.5 * super.calculateFare(km);
    }

    @Override
    public String getDetails(){
        return super.getDetails() + "  |  WiFi: " + hasWifi;
    }


}