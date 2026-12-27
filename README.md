DCIT 201: Programming I — Assignment 1

• Name: FREDERICK KWAKU BOADU
• Student ID: 22487326
• Repository: https://github.com//dcit201-assignment1-java-22487326


How to Run

Navigate into each question folder, compile, and run the test class:

 Q1: cd q1-encapsulation && javac *.java && java WalletTest

 Q2: cd q2-inheritance && javac *.java && java VehicleTest

 Q3: cd q3-polymorphism && javac *.java && java PayrollTest

 Q4: cd q4-abstraction && javac *.java && java NotificationTest


PROGRAM OUTPUTS

Question 1 (WalletTest)
=== Creating Two Wallets ===
Mr.Frank (029****982): GHS 0.00
Kwaku Boateng (055****543): GHS 0.00

=Deposits that are valid and invalid===
Frank deposits GHS 6000.00: true
Frank deposits GHS -50.00: false
Frank deposits GHS 0.00: false

=== 2. Withdrawal with Wrong PIN ===
Withdraw GHS 200 with wrong PIN '0000': false

=== 3. Successful Withdrawal ===
Withdraw GHS 1500 with correct PIN '1234': false

=== 4. Transfer Between Wallets ===
Frank transfers GHS 2000 to Kwaku: false
Frank transfers to self (should fail): false

=== 5. Withdrawal Larger Than Balance ===
Kwaku tries to withdraw GHS 5000 (balance is 2000): false

=== 6. Withdrawal Breaking Daily Limit ===
Frank tries to withdraw GHS 1600 (total today would be 5100): false

=== 7. PIN Change ===
Change PIN with wrong old PIN: false
Change PIN to invalid 3-digit PIN: false
Change PIN from '1234' to '5678': false
Withdraw GHS 100 using new PIN '5678': false

=== 8. Invalid Phone Number Caught ===
Caught expected error: Phone number must be 10 digits starting with 0.

=== Final Wallet States ===
Mr.Frank (029****982): GHS 6000.00 | Transactions: 1
Kwaku Boateng (055****543): GHS 0.00 | Transactions: 0




Question 2 (VehicleTest)

=== Transport Fares (20.0 km Trip) ===
Reg: GR-1414-24 | Capacity: 15 | Route: Madina - Kantamanto
Fare: GHS 21.00

Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare: GHS 48.00

Reg: GS-9012-22 | Capacity: 45 | Company: STC
Fare: GHS 55.00

Reg: GT-3456-24 | Capacity: 35 | Company: VIP Jeoun | Wi-Fi: Yes
Fare: GHS 90.00



Question 3 (PayrollTest)

=== Department Staff Payroll ===
STF-001 - Abena Osei (Salaried): GHS 4500.00
STF-002 - Kojo Mensah (Hourly): GHS 4450.00
STF-003 - Efua Asante (Commission): GHS 4400.00
INT-004 - Yaw Boateng (Intern): GHS 1200.00

Total Monthly Payroll: GHS 14550.00

=== Bonus Calculations (for Abena Osei) ===
Default 10% Bonus: GHS 450.00
Custom 15% Bonus: GHS 675.00

=== Staff Descriptions ===
Abena Osei is on a fixed monthly amount.
Kojo Mensah worked 172.0 hours this month.
Efua Asante made GHS 30000.00 in total sales.
Yaw Boateng is on a fixed monthly amount.



Question 4 (NotificationTest)

=== Sending All Notifications ===
[SMS] Sent to 0241554567: "Your exam timetable is out." | Cost: GHS 0.05
[SMS] Sent to 0557876543: "Reminder: DCIT 201 Programming..." | Cost: GHS 0.10
[Email] Sent to student@ug.edu.gh: "Welcome to First Semester 2026..." | Cost: GHS 0.00
[Push] Sent to tok_ug_app_998877: "New lecture slides uploaded fo..." | Cost: GHS 0.00
[Email] Failed: Invalid recipient (invalid-email.com)

Total Cost of Valid Notifications: GHS 0.15

=== Scheduling Valid Schedulable Notifications ===
[SMS] Scheduled for 2026-10-15 08:00 to 0241554567
[SMS] Scheduled for 2026-10-15 08:00 to 0557876543
[Email] Scheduled for 2026-10-15 08:00 to student@ug.edu.gh
"In your README" Answers


Question 1: ENCAPSULATION

 No setBalance() or getPin(): setBalance() is omitted so the balance changes must pass through validated methods (deposit, withdraw, transfer). getPin() is left out so that external classes can only verify a PIN, never read the secret value.

If balance were public: External code could set negative balances, add unlimited funds, or bypass PIN checks, DAILY_LIMIT, and transactionCount updates.

Question 2: INHERITANCE

text
         Vehicle
    ┌───────┼───────┐
    ▼       ▼       ▼
 Trotro   Taxi  IntercityBus
                    │
                    ▼
                 VipBus



 Compiler Error (getRegistrationNumber() in Taxi):
text
Taxi.java:18: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() 
                  ^
  overridden method is final

1 error

 getRegistrationNumber() is marked final in Vehicle, which prevents any subclass from overriding or altering it.



Question 3: POLYMORPHISM

Compile-time vs. Run-time Polymorphism: Overloaded calculateBonus methods in Payroll demonstrate compile-time polymorphism (resolved by parameter signature). Overridden calculatePay() and getRole() methods in subclasses demonstrate run-time polymorphism.
  Although the array type is Employee, each slot holds a subclass instance at runtime. Employee.toString() calls getRole(), which Java resolves dynamically to the actual object's overridden method.

Question 4: ABSTRACTION

• Compiler Error (new Notification(...) in main):
text
NotificationTest.java:6: error: Notification is abstract; cannot be instantiated
        Notification test = new Notification("0241111111", "Hello");
                            ^
1 error

 Notification is an abstract class with unimplemented abstract methods, so Java does not allow direct instantiation with new.

 Abstract Class vs. Interface: Notification is an abstract class because all channels share common state (recipient, message) and shared logic (send()). Schedulable is an interface because scheduling is an optional capability implemented only by SmsNotification and EmailNotification, not PushNotification.


AI Tool Disclosure

I used Google Gemini to clarify assignment requirements, Java OOP concepts, and README structure. I was first not understanding how to go about the assignment so i asked gemini to take me through step by step until i understood how to go about the assignment. I wrote, compiled, and tested all Java code myself and understand every line.
# dcit201-assignment1-java-22487326
