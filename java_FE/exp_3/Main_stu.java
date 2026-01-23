import java.util.*;
class Student{
int m1, m2, m3;
static int studentcounter = 0;

Student(int m1, int m2, int m3){
this.m1 = m1;
this.m2 = m2;
this.m3 = m3;
studentcounter++;
}
static {
System.out.println("Welcome to University student management system");
}
static void totalstudents(){
System.out.println("Total students enrolled are : "+studentcounter);
}
double bestoftwomarks(){
if(m1 <= m2 && m1 <= m3){
return (m2+m3)/2;
}else if(m2 <= m1 && m2 <= m3){
return (m1+m3)/2;
}else{
return (m1+m2)/2;
}
}}
class Main_stu{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int ch ;
int m1,m2,m3;
System.out.println("Select the operation 2 be done : ");
while (true){
System.out.println("1.add student\n 2.display total students\n3.exit");
ch = sc.nextInt();
switch(ch){
case 1:
System.out.println("Enter the marks of "+(Student.studentcounter+1)+"student ");
System.out.println("Enter the marks 1 : ");
m1  = sc.nextInt();
System.out.println("Enter the marks 2 : ");
m2 = sc.nextInt();
System.out.println("Enter the marks 3 : ");
m3 = sc.nextInt();
Student s = new Student(m1,m2,m3);
System.out.println("Best of two marks of "+Student.studentcounter+" Student");
System.out.println(s.bestoftwomarks());
break;
case 2:
Student.totalstudents();
break;
case 3:
System.exit(1);
}
}}
}
