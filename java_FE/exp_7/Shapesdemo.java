interface circleOps{
double circle_area(double radius);
double perimeter(double radius);
}
interface rectangleOps{
int rectangle_area(int l, int b);
int rectangle_perimeter(int l,int b);
}
interface ShapeOps extends circleOps , rectangleOps{
void show();
}
class shapebase{
String s = "Shapes summary info";
}
class ShapeCalculator extends shapebase implements ShapeOps{
public double circle_area(double radius){
return 3.14 *radius * radius;
}
public double perimeter(double radius){
return 2* 3.14*radius;
}
public int rectangle_area(int l,int b){
return l*b;
}
public int rectangle_perimeter(int l, int b){
return 2*(l+b);
}
public void show(){
System.out.println("shapeOps implemeted");
}
}
class Shapesdemo{
static void usecircle(circleOps c){
System.out.println("area of circle : "+c.circle_area(5));
System.out.println("perimeter of the circle : "+c.perimeter(5));
}
static void userectangle(rectangleOps r){
System.out.println("area of the rectangle : "+r.rectangle_area(4,5));
System.out.println("perimeter of the rectangle : "+r.rectangle_perimeter(4,5));
}
static void useShapeops(ShapeOps s){
s.show();
}
public static void main(String[] args){
ShapeCalculator sc = new ShapeCalculator();
usecircle(sc);
userectangle(sc);
useShapeops(sc);
System.out.println(sc.s);
}
}
