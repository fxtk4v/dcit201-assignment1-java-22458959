// Kweku Agyemfra Boateng
// 22458959

// Q4: Abstraction


public class SmsNotification extends Notification implements Schedulable{

    public SmsNotification(String recipient, String message){
        super(recipient, message);
    }

    

    @Override
    public String getChannel(){
        return "SMS";
    }


    @Override
    public boolean isValidRecipient(){
        if(getRecipient() == "0\\d{9}"){
            return true;
        }

        else{
        return false;
        }
    }

    @Override
    public double getCost(){
        double cost = Math.ceil(getMessage().length() / 160);
        return cost;
    }

    @Override
    public String schedule(String dateTime){
        return dateTime;
    }


}