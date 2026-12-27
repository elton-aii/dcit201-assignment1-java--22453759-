DCIT 201 – Assignment 1: Java Programming

Student Information

- Name: Elton Quaku
- Student ID: 22453759
- Course: DCIT 201 – Programming I
- Academic Year: 2026/2027
- GitHub Repository: https://github.com/elton-aii/dcit201-assignment1-java--22453759-

---

Introduction

This assignment demonstrates the application of four major object-oriented programming concepts in Java: Encapsulation, Inheritance, Polymorphism, and Abstraction.

Each question is implemented in a separate folder with its corresponding Java classes and test program.

---

QUESTION 1: ENCAPSULATION – MOBILE MONEY WALLET

Description

This question implements a Mobile Money Wallet system using encapsulation.

The "MoMoWallet" class contains private attributes such as:

- Owner name
- Phone number
- PIN
- Balance
- Daily withdrawal amount
- Transaction count

The private attributes are accessed and controlled through public methods.

Main Features

- Depositing money into a wallet.
- Withdrawing money using a valid PIN.
- Transferring money between wallets.
- Changing the wallet PIN.
- Validating phone numbers and PINs.
- Enforcing a daily withdrawal limit.
- Displaying masked phone numbers.
- Tracking successful transactions.

Files

- "MoMoWallet.java"
- "WalletTest.java"

How to Run

cd q1-encapsulation
javac *.java
java WalletTest

Test Results

The program was tested with valid and invalid transactions.

Test                    Result
Valid deposit            true
Invalid deposit          false
Wrong PIN withdrawal     false
Successful withdrawal    true
Successful transfer      true
Withdrawal above balance false
Daily limit test         false
PIN changed              true
Withdrawal using new PIN true
Invalid phone number     Exception caught

Final Wallet Details

Wallet Owner  Final Balance
Ama Mensah     GHS 8,400.00
Kofi Asare     GHS 500.00

- Wallet 1 transactions: 4
- Wallet 2 transactions: 1

Explanation

1. Why is there no "setBalance()" method?

A "setBalance()" method would allow the balance to be changed directly without following the wallet's transaction rules. Instead, the balance is modified through controlled methods such as "deposit()", "withdraw()", and "transfer()".

2. Why is the PIN not accessible directly?

The PIN is declared private to protect sensitive information. It can only be used or changed through methods that validate the existing PIN.

3. Why should the balance not be public?

Making the balance public would allow other classes to modify it without authorization or validation. Keeping it private protects the integrity of the wallet.

---

QUESTION 2: INHERITANCE – TRANSPORT FARE SYSTEM

Description

This question demonstrates inheritance by creating different types of vehicles that share common properties and behaviours.

The parent class is "Vehicle", while the subclasses include:

- "Trotro"
- "Taxi"
- "IntercityBus"
- "VipBus"

The subclasses inherit common attributes and methods from their parent classes while implementing their own fare calculations and details.

Class Hierarchy

             Vehicle
                |
       -------------------
       |        |        |
     Trotro   Taxi   IntercityBus
                         |
                       VipBus

Main Features

- Reusing common vehicle attributes through inheritance.
- Calculating fares based on distance.
- Overriding methods in subclasses.
- Applying additional fare charges for air-conditioned taxis.
- Applying VIP fare adjustments.
- Displaying vehicle information.

Files

- "Vehicle.java"
- "Trotro.java"
- "Taxi.java"
- "IntercityBus.java"
- "VipBus.java"
- "VehicleTest.java"

How to Run

cd q2-inheritance
javac *.java
java VehicleTest

Test Results

The vehicles were tested using a distance of 20 kilometres.

Vehicle      Registration Number  Capacity   Fare
Trotro        GR-1234-24             15    GHS 21.00
Taxi          GR-5678-25              4    GHS 48.00
Intercity Bus AS-2345-24             45    GHS 60.00
VIP Bus       GR-9876-25             30    GHS 120.00

Explanation

1. How does inheritance reduce code duplication?

Inheritance allows subclasses to reuse attributes and methods from a parent class instead of writing the same code repeatedly.

2. Why is "getRegistrationNumber()" declared final?

It prevents subclasses from overriding the method, ensuring that the registration number is accessed consistently.

3. What happens when a subclass attempts to override a final method?

The Java compiler produces an error because final methods cannot be overridden.

Example of an illegal override:

@Override
public String getRegistrationNumber() {
    return "NEW-REG";
}

Expected compiler error: the overridden method is final.

---

QUESTION 3: POLYMORPHISM – STAFF PAYROLL SYSTEM

Description

This question demonstrates polymorphism by implementing a payroll system that handles different categories of employees.

The parent class is "Employee", while the subclasses include:

- "HourlyEmployee"
- "CommissionEmployee"
- "Intern"

Each employee type calculates its pay differently by overriding the "calculatePay()" method.

Main Features

- Calculating salaries for different employee categories.
- Overriding methods in subclasses.
- Using method overloading for bonus calculations.
- Calculating total payroll.
- Displaying employee descriptions.
- Using runtime polymorphism to process different employee objects.

Files

- "Employee.java"
- "HourlyEmployee.java"
- "CommissionEmployee.java"
- "Intern.java"
- "Payroll.java"
- "PayrollTest.java"

How to Run

cd q3-polymorphism
javac *.java
java PayrollTest

Test Results

Employee     Role         Pay
Ama Mensah  Salaried  GHS 5,000.00
Kofi Asare   Hourly   GHS 4,750.00
John Doe   Commission GHS 3,000.00
Akosua Boateng Intern GHS 1,200.00

Total Payroll

GHS 13,950.00

Bonus Calculations

Bonus        Amount
10% Bonus  GHS 500.00
15% Bonus  GHS 750.00

Employee Descriptions

- Ama Mensah is on a fixed amount.
- Kofi Asare worked 180.0 hours.
- John Doe made sales of GHS 10,000.00.
- Akosua Boateng is on a fixed amount.

Explanation

1. What is runtime polymorphism?

Runtime polymorphism occurs when a subclass overrides a method of its parent class and the method executed is determined by the actual object at runtime.

2. What is method overloading?

Method overloading occurs when multiple methods have the same name but different parameter lists.

3. What is method overriding?

Method overriding occurs when a subclass provides its own implementation of a method inherited from its parent class.

---

QUESTION 4: ABSTRACTION – STUDENT NOTIFICATION SERVICE

Description

This question demonstrates abstraction by creating an abstract "Notification" class that provides a common structure for different notification types.

The notification types implemented are:

- SMS Notification
- Email Notification
- Push Notification

The system also uses the "Schedulable" interface to allow notifications that support scheduling to be scheduled.

Main Features

- Using an abstract class to define common notification behaviour.
- Implementing SMS, Email, and Push notifications.
- Validating recipients.
- Calculating notification costs.
- Sending notifications.
- Scheduling supported notifications.
- Calculating the total notification cost.

Files

- "Notification.java"
- "Schedulable.java"
- "SmsNotification.java"
- "EmailNotification.java"
- "PushNotification.java"
- "NotificationService.java"
- "NotificationTest.java"

How to Run

cd q4-abstraction
javac *.java
java NotificationTest

Test Results

Notification Type  Recipient       Cost
SMS                0241234567    GHS 0.05
Email          student@gmail.com GHS 0.00
Push Notification tok_1234567890 GHS 0.00
Invalid SMS     Invalid recipient Failed
Long SMS           0559876543    GHS 0.10

Total Notification Cost

GHS 0.15

Scheduled Notifications

The following notifications were successfully scheduled:

- SMS scheduled for 2027-01-05 10:00 AM.
- Email scheduled for 2027-01-05 10:00 AM.
- SMS scheduled for 2027-01-05 10:00 AM.

Explanation

1. Why is "Notification" an abstract class?

The "Notification" class is abstract because it provides a common structure for different notification types but is not intended to be instantiated directly.

2. What happens when an abstract class is instantiated directly?

Java produces a compilation error because abstract classes cannot be instantiated.

Example:

Notification notification = new Notification("Student", "Hello");

Expected compiler error: "Notification" is abstract and cannot be instantiated.

3. What is the difference between an abstract class and an interface?

An abstract class can contain constructors, instance variables, and both abstract and concrete methods. An interface defines a contract that implementing classes must follow and can support multiple inheritance of type.

---

CONCLUSION

This assignment provided practical experience in applying the four major object-oriented programming concepts in Java.

Through the four questions, I demonstrated how encapsulation protects data, inheritance promotes code reuse, polymorphism allows flexible method behaviour, and abstraction provides a common structure for related classes.

The assignment also improved my understanding of Java classes, objects, constructors, method overriding, method overloading, abstract classes, and interfaces.