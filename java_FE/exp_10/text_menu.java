import java.util.*;
class text_menu{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter the text : ");
String text = sc.nextLine();
System.out.println("Enter the keyword : ");
String keyword = sc.nextLine();
while(true){
System.out.println("------MENU--------");
System.out.println("Select the operation to be performed : ");
System.out.println("1.View the character at a chosen position in the text ");
System.out.println("2.Compare the text and the keyword to check whether they match or which one comes forst alphabetically");
System.out.println("3.search for th keyword in the text, its first occurance, replace all occurance with another word ");
System.out.println("4.Extract and display a portion of the text based on start and end position");
System.out.println("5.exit");
int choice = sc.nextInt();
sc.nextLine();
switch(choice){
case 1:
System.out.println("Enter the position of the character to be displayed :");
int pos = sc.nextInt();
sc.nextLine();
if (pos >=0 && pos < text.length()){
System.out.println("Character at the position : "+text.charAt(pos));
}else{
System.out.println("Invalid position");
}
break;
case 2:
int cmp = text.compareTo(keyword);
if(cmp == 0){
System.out.println("Text and keyword are equal :");
}else if(cmp<0){
System.out.println("Text comes before keyword");
}
else{
System.out.println("Text comes after keyword"); 
}
break;
case 3:
int result = text.indexOf(keyword);
if(result == -1){
System.out.println("keyword not found");
}else{
System.out.println("first occurance at : "+result);
System.out.println("Enter the replacing word : ");
String rep = sc.nextLine();
text = text.replace(keyword,rep);
System.out.println("Updated text : "+text);
}
break;
case 4:
System.out.println("Enter the starting position of extraction :");
int s = sc.nextInt();
System.out.println("Enter the ending postion of extraction :");
int e = sc.nextInt();
if(s>=0 && e<text.length() && s<e){
System.out.println("Substring : "+text.substring(s,e));
}else{
System.out.println("Invalid indexes");
}
break;
case 5:
System.out.println("---Exiting---");
System.exit(1);
}
}}
}
