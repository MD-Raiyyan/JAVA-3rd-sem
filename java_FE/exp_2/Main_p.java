class Mypoint{
int x;
int y;
Mypoint(){
this.x = 0;
this.y = 0;
}
Mypoint(int x , int y){
this.x = x;
this.y = y;
}
void setXY(int x, int y){
this.x = x;
this.y = y;
}
int[] getXY(){
return new int[]{x,y};
}
public String toString(){
return "("+x+","+y+")";
}
double distance(int x, int y){
int dx = this.x - x;
int dy = this.y - y;
return Math.sqrt(dx * dx + dy *dy);
}
double distance(Mypoint another){
int dx = this.x - another.x;
int dy = this.y - another.y;
return Math.sqrt(dx *dx + dy*dy);
}
double distance(){
return Math.sqrt(x * x + y * y);
}
}
class Main_p{
public static void main(String[] args){
Mypoint p1 = new Mypoint();
System.out.println("The x and y co- ordinates of p1 are :"+p1);
Mypoint p2 = new Mypoint(3,4);
System.out.println("The x and y co-ordinates of p2 are : "+ p2);
p1.setXY(1,3);
System.out.println("The new X and Y of p1 through setXY are :"+p1);
int[] arr = p2.getXY();
System.out.println("The arry form of p2 is : ["+arr[0]+","+arr[1]+"]");
String s = p1.toString();
System.out.println("the string form of p1 is :"+s);
double d = p1.distance();
System.out.println("Distance from p1 to origin are : "+d);
d = p1.distance(3,4);
System.out.println("Distance from p1 to (3,4) is : "+d);
d = p1.distance(p2);
System.out.println("Distance from p1 to p2 is : "+d);
}
}
