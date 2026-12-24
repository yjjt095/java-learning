import java.util.Scanner;
public class CurrencyConverter{
public static void main(String argv[]){ 
double v=18.58;
double cny=0;
double rub=0;
System.out.print("请输入人民币金额：");
Scanner sc=new Scanner(System.in);
cny=sc.nextDouble();//输入参数放到cny变量中
rub=cny*v;
System.out.println("卢布金额是："+rub);
}
}
