import java.util.Scanner;
public class QuadraticEquation {
private double a; 
private double b; 
private double c; 
public QuadraticEquation(double a, double b, double c) { 
this.a = a; 
this.b = b; 
this.c = c; 
} 
public double getA() { 
return a; 
} 
public double getB() { 
return b; 
} 
public double getC() { 
return c; 
} 
public double getDiscriminant() { 
return b * b - 4 * a * c; 
} 
public double getRoot1() { 
double discriminant = getDiscriminant(); 
if (discriminant >= 0) { 
return (-b + Math.sqrt(discriminant)) / (2 * a); 
} 
return 0; // 如果判别式为负，则返回0 
} 
public double getRoot2() { 
double discriminant = getDiscriminant(); 
if (discriminant >= 0) { 
return (-b - Math.sqrt(discriminant)) / (2 * a); 
} 
return 0; // 如果判别式为负，则返回0 
} 
public static void main(String[] args) {
Scanner sc = new Scanner(System.in); 
// 提示用户输入a, b, c的值 
System.out.print("请输入a的值: "); 
double a = sc.nextDouble(); 
System.out.print("请输入b的值: "); 
double b = sc.nextDouble(); 
System.out.print("请输入c的值: "); 
double c = sc.nextDouble(); 
// 创建QuadraticEquation对象 
QuadraticEquation e = new QuadraticEquation(a, b, c); 
// 获取判别式 
double discriminant = e.getDiscriminant(); 
// 根据判别式的值显示相应的结果 
if (discriminant > 0) { 
System.out.println("方程有两个根: " + e.getRoot1() + " 和 " + e.getRoot2()); 
} else if (discriminant == 0) { 
System.out.println("方程有一个根: " + e.getRoot1()); 
} else { 
System.out.println("该方程无根。"); 
} 
}
}
