// Kweku Agyemfra Boateng 
// 22458959

// Question 1: Encapsulation 


public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin){
        if (phoneNumber.length() != 10 || pin.length() != 4){
            throw new IllegalArgumentException("Invalid phone number or pin length");
        }       
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;

    }

    public boolean deposit(double amount){
        if (amount <= 0){
            System.out.println("Invalid amount!");
            return false;
        }

        else{
            this.transactionCount++;
            this.balance += amount;
            System.out.println("Deposit successful!");
            return true;
        }

    }

    public boolean withdraw(double amount, String pin){
        if (!this.pin.equals(pin) || amount <= 0 || amount > this.balance){
            System.out.println("Transaction failed!");
            return false;
        }
        else if(this.withdrawnToday+amount >  DAILY_LIMIT){
            System.out.println("Daily Limit Exceeded!");
            return false;
        }

        else{
            this.balance -= amount;
            this.withdrawnToday += amount;
            this.transactionCount++;
            System.out.println("Withdrawal successful!");
            return true;
        }
        


    }

    public boolean transfer(MoMoWallet to, double amount, String pin){
        if (to == null || to == this){
            System.out.println("Invalid recipient!");
            return false;
        }

        else{
            this.withdraw(amount, pin);
            to.deposit(amount);
            this.transactionCount++;
            System.out.println("Transfer complete");
            return true;
        }

    }

    public boolean changePin(String oldPin, String newPin){
        if (!this.pin.equals(oldPin) || newPin.length() != 4){
            System.out.println("Wrong Pin! or Invalid new pin");
            return false;
        }

        else{
            this.pin = newPin;
            System.out.println("Pin changed successfully!");
            return true;
        }
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public double getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone(){
        return phoneNumber.substring(0,3) + "*".repeat(4) + phoneNumber.substring(7);
    }

    @Override
    public String toString(){
        return ownerName + " (" + getMaskedPhone() + ") : " + String.format("%.2f", balance);
    }










}
