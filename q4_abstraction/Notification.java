// Kweku Agyemfra Boateng
// 22458959

// Q4: Abstraction


public abstract class Notification{
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message){
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient(){
        return recipient;
    }

    public String getMessage(){
        return message;
    }

    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();

    public final String send(){
        if(isValidRecipient() == false){
            return "Invalid recipient";
        }

        else{
            return "Channel: " + getChannel() + "  |  Recipient: " + recipient + "  |  Message: " + message.substring(0, 31) + ".".repeat(3) + "  |  Cost: " + getCost();

        }
    }
}