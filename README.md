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
-open the terminal and navigate to The right path
-type these command line;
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

*This error says that the getRegistrationNumber() method in the Vehicle class was created with the final keyword which prevents other classes from overriding the method.


Q3: POLYMORPHISM
to run this question;
-open the terminal and navigate to the right path
-type these command lines;
  java *.java
  java PayrollTest

copy of output;
ID: 00015H  |  Name: Ama  |  Role: Hourly  |  Pay: GHS245.0
ID: 00022C  |  Name: Philip  |  Role: Commission  |  Pay: GHS1836.0
ID: 00097I  |  Name: Rahim  |  Role: Intern  |  Pay: GHS1200.0
Total Payroll: 3281.0
Bonus for Rahim: 120.0
35% Bonus for Rahim: 420.0
Ama's Hours Worked: 7.0
Philip's Total Sales: 28
Rahim's on a fixed amount.

*Run-time polymorphism is shown by the `Employee[] employees2` array in `PayrollTest`. It holds `HourlyEmployee`, `CommissionEmployee`, and `Intern` objects. When `Payroll.totalPayroll()` calls `calculatePay()` on each `Employee` reference, Java runs the overridden method for that object's actual class. `Employee.toString()` also calls `getRole()` and `calculatePay()`, which dispatch to the actual employee object's implementations.

*Compile-time polymorphism is shown by the overloaded `Payroll.calculateBonus()` methods: one accepts an `Employee`, and the other accepts an `Employee` and a percentage. The compiler selects which overload to call based on the method arguments, as seen in the two bonus calls in `PayrollTest`.

*Each employee prints the correct role because `Employee.toString()` calls `getRole()`, and Java dynamically dispatches that call to the override belonging to the actual object (`HourlyEmployee`, `CommissionEmployee`, or `Intern`). The array's `Employee[]` type determines what references it can hold, but does not change the class of the objects or which overridden method runs.



Q4: ABSTRACTION
to run this program;
-open the terminal and navigate to the right path
-type these command lines;
  javac *.java
  java NotificationTest

copy of output;
Channel: Email  |  Recipient: raymond01@gmail.com  |  Message: Account registration confirmati...  |  Cost: 0.0
Invalid recipient
Channel: SMS  |  Recipient: 0522308008  |  Message: Payment made for GHS 850.00 to ...  |  Cost: 0.05
Total Cost: 0.05

*Compiler error;
NotificationTest.java:27: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0222219393", "hii howre you");
                         ^
1 error
*I got this error because Notification is an abstract class and so they cannot be instantiated

*Notification is an abstract class because it represents a general notification and provides shared fields, getters

*Schedulable is an interface because scheduling is an optional ability rather than part of every notification's shared data or behavior



I used Claude while doing this assignment. I used it in these ways;
-explain what some questions were asking
-explain Java concepts such as constants, inheritance, overloading and `instanceof`


