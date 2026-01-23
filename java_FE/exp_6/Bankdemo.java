import accounts.Account;
import services.Interest;

public class Bankdemo{
public static void main(String[] args){
Account a = new Account(13335,"ryan",1500);
a.accdetails();
a.deposit(200);
a.withdrawl(200);
Interest In = new Interest();
System.out.println("balance after interest is : "+
In.afterinterest(a.getbalance()));
}
}
