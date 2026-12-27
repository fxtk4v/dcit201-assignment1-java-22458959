// Kweku Agyemfra Boateng
// 22458959

// Question 2: Inheritance


public class Taxi extends Vehicle{
    private static final int TAXI_CAPACITY = 4;
    private boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned){
        super(reg, TAXI_CAPACITY, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km){
        if(this.airConditioned = false){
            return super.calculateFare(km);
        }

        else{
            double airConditionedCharge = 20/100 * super.calculateFare(km);

            return airConditionedCharge + super.calculateFare(km);

        }
            
    }

    @Override
    public String getDetails(){
        return super.getDetails() + "  |  AC: " + airConditioned;
    }

 

}