// Kweku Agyemfra Boateng
// 22458959

// Q4: Abstraction


public class PushNotification extends Notification{
    
    public PushNotification(String recipient, String message){
        super(recipient, message);
    }

    @Override
    public String getChannel(){
        return "Push";
    }

    @Override
    public boolean isValidRecipient(){
        if(getRecipient().startsWith("tok_") && getRecipient().length() >= 12){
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
}
