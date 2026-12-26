public class VehicleTest {
    public static void main(String[] args){

        Taxi taxi1 = new Taxi("GT-2818-17", 15, true);

        Trotro trotro1 = new Trotro("GA-4882-10", 16, 8, "Accra");

        VipBus bus1 = new VipBus("GR-125-20", 35, 20, "Metro Mass", true);


        Vehicle[] vehicles = new Vehicle[3];
        Vehicle[] vehicles2 = {trotro1, taxi1, bus1};

    

        for(Vehicle v : vehicles2){

            System.out.println(v.getDetails());

            System.out.println("Fare: " + v.calculateFare(20));


        }


    }
}
