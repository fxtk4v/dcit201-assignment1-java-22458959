// Kweku Agyemfra Boateng
// 22458959

// Q4: Abstraction

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private final List<Notification> notifications = new ArrayList<>();

    public void add(Notification n){
        notifications.add(n);
    }

    public String sendAll(){
        double totalCost = 0.0;

        for(Notification n : notifications){
            System.out.println(n.send());

            if(n.isValidRecipient() == true){
                totalCost += n.getCost();
            }
            
        }
        
        return "Total Cost: " + totalCost;
    }

    public void scheduleAll(String dateTime){
        for(Notification n : notifications){
            if(n instanceof Schedulable s){
                s.schedule(dateTime);
            }
        }
    }
}
