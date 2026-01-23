import java.util.HashSet;
import java.util.Iterator;
import java.util.*;
class UNI{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
HashSet<String> students = new HashSet<>();
while(true){
System.out.println("Enter the choice to be performed");
System.out.println("1.Add student");
System.out.println("2.display students");
System.out.println("3. remove a student :");
System.out.println("4. exit");
int ch = sc.nextInt();
sc.nextLine();
switch(ch){
case 1:
System.out.println("Enter the name of the student to be added :");
String name = sc.nextLine();
if (students.add(name)){
System.out.println("Name added");
}else{
System.out.println("duplicate names not allowed");
}
break;
case 2:
System.out.println("students names");
Iterator<String> it = students.iterator();
while(it.hasNext()){
System.out.println(it.next());
}
break;
case 3:
System.out.println("Enter the name of the student to be removed :");
String rm = sc.nextLine();
if(students.remove(rm)){
System.out.println("Student removed : "+rm);
}
else{
System.out.println("Student Not found");
}
break;
case 4:
System.out.println("----Exiting-----");
System.exit(1);
}
}
}
}
