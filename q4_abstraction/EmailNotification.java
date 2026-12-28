// Kweku Agyemfra Boateng
// 22458959

// Q4: Abstraction


public class EmailNotification extends Notification implements Schedulable{
    
    public EmailNotification(String recipient, String message){
        super(recipient, message);
    }

    @Override
    public String getChannel(){
        return "Email";

    }

    @Override
    public boolean isValidRecipient(){
       
        int at = getRecipient().indexOf('@');
        if(at >= 0 && getRecipient().indexOf('.', at + 1) >= 0){
            return true;
        }

        else{
            return false;
        }
        
    }

    @Override
    public double getCost(){
        return 0;
    }

    @Override
    public String schedule(String dateTime){
        return dateTime;
    }
}