class car{
int speed;
double regularprice;
String color;

car(int speed, double regularprice,String color){
this.speed = speed;
this.regularprice = regularprice;
this.color = color;
}
double getsaleprice(){
return regularprice;
}}
class Truck extends car{
int weight;
Truck(int speed, double regularprice,String color, int weight){
super(speed,regularprice,color);
this.weight = weight;
}
double getsaleprice(){
if (weight >2000){
return super.getsaleprice() *0.90;
}else{
return super.getsaleprice()  * 0.80;
}
}
}
class Ford extends car{
int year;
int manufacturerDiscount;
Ford(int s,double rp,String c,int year, int manufacturerDiscount){
super(s,rp,c);
this.year = year;
this.manufacturerDiscount = manufacturerDiscount;
}
double getsaleprice(){
return super.getsaleprice() - manufacturerDiscount;
}
}
class sedan extends car{
int length ;
sedan(int s,double rp,String c, int length){
super(s,rp,c);
this.length = length;
}
double getsaleprice(){
if (length > 20){
 return super.getsaleprice()  * 0.95;
}
else{
return super.getsaleprice()  *0.90;
}
}
}
class mycar{
public static void main(String[] args){
Truck t = new Truck(100,10000,"brown",1000);
Ford f = new Ford(200,100000,"blue",2022,3000);
sedan s = new sedan(150,100000,"orange",10);
System.out.println("the saling price of truck is : "+t.getsaleprice());
System.out.println("the saling price of ford is : "+f.getsaleprice());
System.out.println("the saling price of sedan is : "+s.getsaleprice());
}
}
