import java.util.*;
class TooOlder extends Exception{
public TooOlder(String msg){
super(msg);
}
}
class TooYounger extends Exception{
public TooYounger(String msg){
super(msg);
}
}
class eligible{
static void emp_det(String name,int age) throws TooOlder, TooYounger{
if(age>45){
throw new TooOlder("age above 45 : Not eligible");
}else if(age < 18){
throw new TooYounger("age below 18 : Not eligible");
}
else{
System.out.println("Candidate eligible");
System.out.println("Candidate name : "+name);}
}
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter the name of the candidate");
String n = sc.nextLine();
System.out.println("Enter the age of the candidate : ");
int age = sc.nextInt();
try {
emp_det(n,age);
}catch(TooOlder e){
System.out.println(e.getMessage());
}catch(TooYounger e){
System.out.println(e.getMessage());
}
}
}
