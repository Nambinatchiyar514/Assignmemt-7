    //Assignment 7
/*1. All the banks operating in India are controlled by the RBI. RBI has set a well defined guideline (e.g. minimum
interest rate, minimum balance allowed, maximum withdrawal limit etc) which all banks must follow. For example,
suppose RBI has set the minimum interest rate applicable to a saving bank account to be 4% annually; however, banks
are free to use the 4% interest rate or to set any rates above it.
Write a program to implement bank functionality in the above scenario. Note: Create few classes namely Customer,
Account, RBI (Base Class) and few derived classes (SBI, ICICI, PNB etc). Assume and implement required member
variables and methods in each class.
Hint:
class Customer
{
//Personal Details ...
// Few functions ...
}
class Account
{
// Account Detail ...
// Few functions ...
}
abstract class RBI
{
Customer c; //hasA relationship
Account a; //hasA relationship
..
public abstract double getInterestRate();
public abstract double getWithdrawalLimit();
}
class SBI extends RBI
{
//Use RBI functionality or define own functionality.
}
class ICICI extends RBI
{
//Use RBI functionality or define own functionality.
}*/
class Customer{
	private String name;
	private long phoneNumber;
  public Customer (String name,long phoneNumber){
	this.name = name;
	this.phoneNumber = phoneNumber;
 }
  public void display(){
	System.out.println("AccountHolderName : " + name);
	System.out.println("AccountHolder phoneNumber :" + phoneNumber);
 }
}
class Account{
    private String AccountNumber;
	private String IfscCode;
	private double Balance;
	public  Account(String AccountNumber,String IfscCode,double Balance){
		this.AccountNumber = AccountNumber;
		this.IfscCode = IfscCode;
		this.Balance = Balance;
	}
	public void display(){
		System.out.println("AccountNumber : "+AccountNumber);
		System.out.println("IfscCode      : "+IfscCode);
		System.out.println("Balance       : "+Balance);
	}
}
class RBI{
	Customer c;
	Account a;
    public RBI(Customer c,Account a){
	this.c = c;
	this.a = a;
    }
  public double getInterestRate(){
      return 2.0;
}
  public double getWithdrawalLimit(){
    return 1000.00;
  }
  void DisplayDetails(){
	  System.out.println(" RBI bank information");
	  c.display();
	  a.display();
	  System.out.println(" RBI interestRate:"+ getInterestRate());
	  System.out.println(" RBI withdrawalLimit:"+ getWithdrawalLimit());   
  }
}
class SBI extends RBI {
	public SBI (Customer c , Account a){
		super(c,a);
	}
	public double getInterestRate(){
		return 3.0;
	}
	public double getWithdrawalLimit(){
		return 500.00;
	}
	public void displayDetails(){
		System.out.println("SBI bank information ; ");
		c.display();
		a.display();
		System.out.println("SBI bank InterestRate : " + getInterestRate());
		System.out.println("SBI bank withdrawalLimit: " + getWithdrawalLimit());
	}
}
class ICIC extends RBI{
   public ICIC(Customer c , Account a){
	super(c,a);
    }
	public double getInterestRate(){
		return 5.0;
	}
	public double getWithdrawalLimit(){
		return 700;
	}
	public void displayDetails(){
		System.out.println("ICIC bank information ; ");
		c.display();
		a.display();
		System.out.println("ICIC bank InterestRate : " + getInterestRate());
		System.out.println("ICIC bank withdrawal limit:"+getWithdrawalLimit());
	}
}
class PNB extends RBI{
	public PNB(Customer c , Account a){
	     super(c,a);
    }
	public double getInterestRate(){
		return 7.0;
	}
	public double getWithdrawalLimit(){
		return 1500.00;
	}
	public void displayDetails(){
		System.out.println("PNB bank information ; ");
		c.display();
		a.display();
		System.out.println("PNB bank InterestRate : " + getInterestRate());
		System.out.println("PNB bank withdrawal limit:"+getWithdrawalLimit());
	}
}
class BankingInform{
	public static void main(String [] args){
		Customer c1 = new Customer("nandhini",78232487);
		Account a1 = new Account("6768708986","7363996296",10000);
		SBI s = new SBI(c1,a1);
		s.displayDetails();
		
		Customer c2 = new Customer("maha",782324887);
		Account a2 = new Account("6768789086","7326399696",60000);
		SBI j = new SBI(c1,a1);
		j.displayDetails();
		
		Customer c3 = new Customer("laks",78232487);
		Account a3 = new Account("6768788986","7363399696",50000);
		SBI k = new SBI(c1,a1);
		k.displayDetails();
	}
}
// outputSBI bank information ;
/*AccountHolderName : nandhini
AccountHolder phoneNumber :78232487
AccountNumber : 6768708986
IfscCode      : 7363996296
Balance       : 10000.0
SBI bank InterestRate : 3.0
SBI bank withdrawalLimit: 500.0
SBI bank information ;
AccountHolderName : nandhini
AccountHolder phoneNumber :78232487
AccountNumber : 6768708986
IfscCode      : 7363996296
Balance       : 10000.0
SBI bank InterestRate : 3.0
SBI bank withdrawalLimit: 500.0
SBI bank information ;
AccountHolderName : nandhini
AccountHolder phoneNumber :78232487
AccountNumber : 6768708986
IfscCode      : 7363996296
Balance       : 10000.0
SBI bank InterestRate : 3.0
SBI bank withdrawalLimit: 500.0 */

/*2. Design a Payment Gateway System using an interface named PaymentMethod with a method pay(double amount).
Implement this interface in different classes like CreditCardPayment, DebitCardPayment, and UPIPayment. Write a
main class where you can accept payment using different methods.*/

interface PaymentMethod{
	void pay(double amount);
}
class CreditCardPayment implements PaymentMethod{
	public void pay(double amount){
		System.out.println("paid $" + amount+ " using Credit Card.");
	}
}
class DebitCardPayment implements PaymentMethod{
	public void pay(double amount){
		System.out.println("paid $" + amount+ " using debit Card.");
    }
}
class UPIPayment implements PaymentMethod{
	public void pay(double amount){
		System.out.println("paid $" + amount+ " using  UPI .");
	}
}
class PaymentGateway{
	public static void main(String [] args){
		PaymentMethod method;
		method = new CreditCardPayment();
		method.pay(5000.00);
		method = new DebitCardPayment();
		method.pay(7000.00);
		method = new UPIPayment();
		method.pay(4000.00);
	}
}
// output
/*paid $5000.0 using Credit Card.
paid $7000.0 using debit Card.
paid $4000.0 using  UPI .*/

/*3. Create a Java application to manage employees in a company. Define an abstract class Employee with a method
calculateSalary(). Then create two subclasses FullTimeEmployee and PartTimeEmployee that override calculateSalary()
method based on their working type. Demonstrate runtime polymorphism by calling calculateSalary() on different types
of employees using the Employee reference.*/

abstract class Employee{
	String name;
	int id;
	Employee(String name,int id){
		this.name = name;
		this.id = id;
	}
	abstract void calculateSalary();
}
class FullTimeEmployee extends Employee{
	double monthlySalary;
	FullTimeEmployee(String name,int id,double monthlySalary){
		super(name,id);
		this.monthlySalary = monthlySalary;
	}
	void calculateSalary(){
		System.out.println("Full-Time-Employee salary: $" + monthlySalary);
	}
}
class PartTimeEmployee extends Employee{
	int hoursWorked;
	double hourRate;
	PartTimeEmployee(String name,int id ,int hoursWorked,double hourRate){
	  super(name,id);
	  this.hoursWorked = hoursWorked;
	  this.hourRate = hourRate;
    }
    void calculateSalary(){
      double salary = hoursWorked * hourRate;
	  System.out.println("part - time employee salary: $ " + salary);
	}
}
class EmplyeeManager{
	public static void main(String [] args){
		Employee e1 = new FullTimeEmployee("nandhini",107,20000);
		Employee e2 = new PartTimeEmployee("laks",103,100, 5000);
		e1.calculateSalary();
		e2.calculateSalary();
	}
}
//output 
/*Full-Time-Employee salary: $20000.0
part - time employee salary: $ 500000.0*/

 /*4. Create a Java application to manage employees in a company. Define an Interface Employee with a method
calculateSalary(). Then create two subclasses FullTimeEmployee and PartTimeEmployee that override calculateSalary()
method based on their working type. Demonstrate runtime polymorphism by calling calculateSalary() on different types
of employees using the Employee reference.*/

interface Employee1{
	void calculateSalary();
}
class FullTimeEmployee1 implements Employee1{
	String name;
	double monthlySalary;
	FullTimeEmployee1(String name,double monthlySalary){
		this.name = name;
		this.monthlySalary = monthlySalary;
	}
	public void calculateSalary(){
		System.out.println(" Full-Time-Employee"+name + "salary $" + monthlySalary);
	}
}
class PartTimeEmployee1 implements Employee1{
	String name;
	int hoursWorked;
	double hourRate;
	PartTimeEmployee1(String name,int hoursWorked,double hourRate){
		this.name = name;
		this.hoursWorked = hoursWorked;
		this.hourRate = hourRate;
	}
	public void calculateSalary(){
		double salary = hoursWorked * hourRate;
		System.out.println("PartTimeEmployee" + name + " salary: $"+ salary);
	}
}
class Company{
	public static void main(String [] args){
		Employee1 em1 = new FullTimeEmployee1("siva",20000);
		Employee1 em2 = new PartTimeEmployee1("maha",100, 250.00);
		em1.calculateSalary();
		em2.calculateSalary();
	}
}
// output 
/*Full-Time-Employeesivasalary $20000.0
PartTimeEmployeemaha salary: $25000.0*/

/*5. Develop a Java application for a Ticket Booking System that allows users to book tickets for different types of
transportation modes such as Bus, Train, and Flight.
 Define a common interface or abstract class Ticket with a method bookTicket() that each transportation mode
must implement differently.
 Create classes BusTicket, TrainTicket, and FlightTicket that extend the abstract class or implement the
interface.
 Demonstrate runtime polymorphism by calling the bookTicket() method using a reference of the base
class/interface.*/

interface Ticket {
	void Booking();
}
  class Bus implements Ticket{
	private String name;
	private String place;
	private String date;
  
   public Bus(String name,String place,String date){
	this.name = name;
	this.place = place;
	this.date = date;
   }
    public void Booking(){
		System.out.println(" Flight ticket booking");
		System.out.println(" name : " + name);
		System.out.println(" place: " + place);
		System.out.println(" date : " + date);
	}
}
  class Train implements Ticket{
	private String name;
	private String place;
	private String date;
    private double seatNO;
    private String gender;
  
   public Train(String name,String place,String date,double seatNO,String gender){
	this.name = name;
	this.place = place;
	this.date = date;
	this.seatNO = seatNO;
	this.gender = gender;
   }
   public void Booking(){
	System.out.println(" Train ticket booking");
	System.out.println(" name : " + name);
	System.out.println(" place: " + place);
	System.out.println(" date : " + date);
	System.out.println(" seatNo : " + seatNO);
	System.out.println(" gender " + gender);
  }
}
class Flight implements Ticket{
	private String name;
	private String place;
	private String date;
    private double seatNO;
    private String gender;
 
   public Flight(String name,String place,String date,double seatNO,String gender){
	this.name = name;
	this.place = place;
	this.date = date;
	this.seatNO = seatNO;
	this.gender = gender;
  }
   public void Booking(){
	System.out.println(" Flight ticket booking");
	System.out.println(" name : " + name);
	System.out.println(" place: " + place);
	System.out.println(" date : " + date);
	System.out.println(" seatNo : " + seatNO);
	System.out.println(" gender " + gender);
   }
}
class Transportation{
	public static void main(String [] arg){
		Ticket t1 = new Bus("nandhini","Tirunelveli","01-08-2025");
		t1.Booking();
		Ticket t2 = new Train("esanika","tiruchandur","01-08-2025",305.0,"female");
		t2.Booking();
		Ticket t3 = new Flight("selvashree","banglore","01-08-2025",222.0,"female");
		t3.Booking();
	}
}
//output 
 /*Flight ticket booking
 name : nandhini
 place: Tirunelveli
 date : 01-08-2025
 Train ticket booking
 name : esanika
 place: tiruchandur
 date : 01-08-2025
 seatNo : 305.0
 gender female
 Flight ticket booking
 name : selvashree
 place: banglore
 date : 01-08-2025
 seatNo : 222.0
 gender female*/

 

	

   






















