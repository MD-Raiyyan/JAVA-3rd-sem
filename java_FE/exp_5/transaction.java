import java.util.*;
class Payment{
double amount;
Payment(double pay){
amount = pay;
}
void processing(){
System.out.println("processing payment of : "+amount);}
}
class Creditcardpayment extends Payment{
Creditcardpayment(double amount){
super(amount);
}
void processing(){
double fee = amount * 0.02;
double total = amount + fee;
System.out.println("Credit card payment");
System.out.println("2% charge applied as fee : "+fee);
System.out.println("Total payment with charges : "+total);
}
}
class UPI extends Payment{
UPI(double amount){
super(amount);
}
void processing(){
double fee = 5;
double total = amount + fee;
System.out.println("UPI payment");
System.out.println("platform fee : "+fee);
System.out.println("Total payment with charges : "+total);
}
}
class NetBanking extends Payment{
NetBanking(double amount){
super(amount);
}
void processing(){
double fee = amount * 1.5;
double total = amount + fee;
System.out.println("Net Banking payment");
System.out.println("1.5% charge applied as fee : "+fee);
System.out.println("Total payment with charges : "+total);
}
}
class transaction{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter the amount of payment : ");
int amount = sc.nextInt();
System.out.println("Enter the mode of payment : ");
System.out.println("1.Credit Card\n2.UPI\n3.NetBanking\n");
int ch = sc.nextInt();
Payment p;
switch(ch){
case 1:
p = new Creditcardpayment(amount);
break;
case 2:
p = new UPI(amount);
break;
case 3:
p = new NetBanking(amount);
break;
default :
System.out.println("Invalid mode ");
return;
}
p.processing();
}
}
