// Kweku Agyemfra Boateng 
// 22458959

// Question 1: Encapsulation 


public class WalletTest {
    public static void main(String[] args){
        MoMoWallet abdulWallet = new MoMoWallet("Abdul Razak", "0244576890", "2819");

        MoMoWallet abigailWallet = new MoMoWallet("Abigail Yeboah", "0553226967", "5490");

        // Valid deposit
        abdulWallet.deposit(8000.0);

        // Invalid deposit
        abigailWallet.deposit(-300.0);

        
        // Wrong pin withdrawal(Invalid)
        abdulWallet.withdraw(1500, "2219");

        // successful withdrawal
        abdulWallet.withdraw(2500, "2819");


        // successful transfer
        abdulWallet.transfer(abigailWallet, 700, "2819");

        // insuffiecient balance(failed withdrawal)
        abigailWallet.withdraw(1000, "5490");

        // limit reached
        abdulWallet.withdraw(2500, "2819");

        // successful pin change 
        abigailWallet.changePin("5490", "0192");


        // invalid phone number
        try{
             MoMoWallet charlesWallet = new MoMoWallet("Charles Frimpong", "053440900", "4451");
        }
        catch(IllegalArgumentException errormessage){
            System.out.println(errormessage.getMessage());
        }
       

        System.out.println("Abdul's wallet: " + abdulWallet.toString());
        System.out.println("Abigail's wallet: " + abigailWallet.toString());


    }
}
