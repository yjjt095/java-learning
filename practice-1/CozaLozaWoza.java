public class CozaLozaWoza{
public static void main(String argv[]){ 
int k=0;
for(int i=1;i<=110;i++){
if(i%3==0&&i%5==0&&i%7==0)System.out.print("CozaLozaWoza");
else if(i%3==0&&i%5==0)System.out.print("CozaLoza");
else if(i%3==0&&i%7==0)System.out.print("CozaWoza");
else if(i%5==0&&i%7==0)System.out.print("LozaWoza");
else if(i%3==0)System.out.print("Coza");
else if(i%5==0)System.out.print("Loza");
else if(i%7==0)System.out.print("Woza");
else System.out.print(i);
k++;
if(k==11){System.out.println();k=0;}
else System.out.print(" ");
}
}
}
