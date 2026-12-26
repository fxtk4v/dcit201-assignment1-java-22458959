# dcit201-assignment1-java-22458959

Kweku Agyemfra Boateng 
22458959

link to public repository: https://github.com/fxtk4v/dcit201-assignment1-java-22458959

Q1: ENCAPSULATION
to run this question;
-open the terminal and navigate to the right path
-type these command line;
  javac *.java
  java WalletTest

copy of output;
Deposit successful!
Invalid amount!
Transaction failed!
Withdrawal successful!
Withdrawal successful!
Deposit successful!
Transfer complete
Transaction failed!
Daily Limit Exceeded!
Pin changed successfully!
Invalid phone number or pin length
Abdul's wallet: Abdul Razak (024****890) : 4800.00
Abigail's wallet: Abigail Yeboah (055****967) : 700.00

*The reason why the class has no setBalance() method is to prevent a case where the user can just set the balance without depositing
*The class has no getPin() method because the wallet's pin is confidential and not be accessible to any other classes
*if the balance were not public other classes could easily change the value


Q2: INHERITANCE
to run this question;
- open the terminal and navigate to The right path
- type these command line;
   javac *.java
   java VehicleTest

copy of output;
Reg: GA-4882-10  |  Capacity: 16  |  Route: Accra
Fare: 24.0
Reg: GT-2818-17  |  Capacity: 4  |  AC: true
Fare: 45.0
Reg: GR-125-20  |  Capacity: 35  |  Company Name: Metro Mass  |  WiFi: true
Fare: 75.0

*Class hieracy;
      Vehicle
      /  |   \
Trotro  Taxi  IntercityBus
                    |
                  VipBus

*Complier error from trying to Override getRegistrationNumber();
Taxi.java:37: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber(){
                  ^
  overridden method is final
1 error

* This error says that the getRegistrationNumber() method in the Vehicle class was created with the final keyword which prevents other classes from overriding the method.











