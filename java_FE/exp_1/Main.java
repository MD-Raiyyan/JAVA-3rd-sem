import java.util.*;
class Employee{
String name,ID,Dept,Desig;
int age;
double salary;
Employee(String n, String id,String dept, String design,int a,double s){
name = n;ID = id;Dept = dept;Desig = design ; age = a; salary = s;}
void display(){
System.out.println("name : "+ name);
System.out.println("Id : "+ID);
System.out.println("Department : "+Dept);
System.out.println("Designation : "+Desig);
System.out.println("Age : "+age);
System.out.println("Salary : "+salary);
System.out.println("------------------");
}
}
class Main{
public static void main(String[] args){
int n;
Scanner sc = new Scanner(System.in);
System.out.println("Enter the number of total Employees:");
n = sc.nextInt();
sc.nextLine();
Employee []emp = new Employee[n];
for (int i=0; i<n;i++){
System.out.println("enter the details of "+(i+1)+"th employee");
System.out.println("name of "+(i+1)+"th emp: ");String na;
na = sc.nextLine();
System.out.println("Id of "+(i+1)+"th emp: ");String ids;
ids =sc.nextLine();
System.out.println("Department of "+(i+1)+"th employee");String dep;
dep = sc.nextLine();
System.out.println("Desgnation of "+(i+1)+"th emp: ");String d;
d = sc.nextLine();
System.out.println("age of the "+(i+1)+"th emp : ");int a;
a = sc.nextInt();
System.out.println("Salary of the "+(i+1)+"th emp : ");double da;
da = sc.nextDouble();
sc.nextLine();
emp[i] = new Employee(na,ids,dep,d,a,da);
}
System.out.println("the total employees are");
for (int i = 0 ; i<5;i++){
System.out.println("Employee "+(i+1));
emp[i].display();
}
double Sal=0;
Employee highestpaidmanager=null;
for(int i = 0;  i<n ;i++){
if(emp[i].Dept.trim().equalsIgnoreCase("sales")){
Sal += emp[i].salary;
}
if(emp[i].Dept.trim().equalsIgnoreCase("Purchase") && emp[i].Desig.trim().equalsIgnoreCase("Manager")){
if(highestpaidmanager == null || emp[i].salary > highestpaidmanager.salary){highestpaidmanager = emp[i];}}}
System.out.println("total salary og the employess in sales department is : "+Sal);
System.out.println("Highest paid manager in purchase department is : ");
if (highestpaidmanager != null) {
    highestpaidmanager.display();
} else {
    System.out.println("No manager found in purchase department");
}

}}
