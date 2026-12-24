class Triangle{
private double a,b,c;
public Triangle(double a,double b,double c) {
this.a=a;
this.b=b;
this.c=c;
}
public double perimeter(){
return a+b+c;
}
public double area(){
double i=(a+b+c)*(a+b-c)*(a+c-b)*(b+c-a);
i=Math.sqrt(i)/4;
return i;
}
}
class Rectangle{
private double a;
public Rectangle(double a) {
this.a=a;
}
public double perimeter(){
return a*4;
}
public double area(){
return a*a;
}
}
class Circle{
private double a;
public Circle(double a) {
this.a=a;
}
public double perimeter(){
return a*2*3.14;
}
public double area(){
return a*a*3.14;
}
}
class RegularPentagon{
private double a;
public RegularPentagon(double a) {
this.a=a;
}
public double perimeter(){
return a*5;
}
public double area(){
return 1.72*a*a;
}
}
public class Graphics{
public static void main(String[] args) {
Triangle triangle = new Triangle(3, 4, 5); 
Rectangle rectangle = new Rectangle(4); 
Circle circle = new Circle(3); 
RegularPentagon pentagon = new RegularPentagon(2); 
System.out.println("Triangle:"); 
System.out.println("Perimeter: " + triangle.perimeter()); 
System.out.println("Area: " + triangle.area()); 
System.out.println("Rectangle:"); 
System.out.println("Perimeter: " + rectangle.perimeter()); 
System.out.println("Area: " + rectangle.area()); 
System.out.println("Circle:"); 
System.out.println("Perimeter: " + circle.perimeter()); 
System.out.println("Area: " + circle.area()); 
System.out.println("Regular Pentagon:"); 
System.out.println("Perimeter: " + pentagon.perimeter()); 
System.out.println("Area: " + pentagon.area()); 
}
}
