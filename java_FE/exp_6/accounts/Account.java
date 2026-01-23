package accounts;
public class Account{
int accNum;
String name;
double balance;
public Account(int a, String n,double b){
accNum = a;
name = n;
balance = b;
}
public void deposit(double amount){
System.out.println("Deposit amount : "+amount);
balance += amount;
System.out.println("Balance after depositing : "+balance);
}
public void withdrawl(double amount){
System.out.println("Withdrawl amount : "+amount);
balance -= amount;
System.out.println("Balance after Withdrawl : "+balance);
}
public double getbalance(){
return balance;
}
public void accdetails(){
System.out.println("customer name : "+name);
System.out.println("account number : "+accNum);
System.out.println("Balance : ₹"+balance);
}
}
