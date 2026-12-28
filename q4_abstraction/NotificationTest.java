// Kweku Agyemfra Boateng
// 22458959

// Q4: Abstraction


public class NotificationTest {
    public static void main(String[] args){

        NotificationService notifications = new NotificationService();


        EmailNotification email_notification1 = new EmailNotification("raymond01@gmail.com", "Account registration confirmation: Thank you for creating an account with us.");

        PushNotification push_notification1 = new PushNotification("tok_savygo", "You have new messages!");

        SmsNotification sms_notification1 = new SmsNotification("0522308008", "Payment made for GHS 850.00 to MELCOM GHANA LTD. Current Balance: GHS 7625.00. Reference: Groceries. Fee charged: GHS 0.00. Transaction ID: 228491030112. Thank you for using MTN MobileMoney.");

        notifications.add(email_notification1);
        notifications.add(push_notification1);
        notifications.add(sms_notification1);

        System.out.println(notifications.sendAll());
        notifications.scheduleAll("01/01/27");
    }
    
}
