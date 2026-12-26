// Kweku Agyemfra Boateng
// 22458959

// Question 2: Inheritance


public class IntercityBus extends Vehicle{
    private String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company){
        super(registrationNumber, capacity, baseFare);
        this.company = company;

    }

    @Override
    public String getDetails(){
        return super.getDetails() + "  |  Company Name: " + company;
    }

    public String getCompany(){
        return company;
    }
}