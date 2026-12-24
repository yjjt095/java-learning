public class narcissistic_number{
public static void main(String argv[]){
for(int i=100;i<1000;i++){
int b=i/100;//百位
int s=i/10%10;//十位
int g=i%10;//个位
if(s*s*s+b*b*b+g*g*g==i)
System.out.println(i);
}
}
}
