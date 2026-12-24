public class Car {
private String brand;
private double engineDisplacement;
private double speed=0;// 当前速度，初始为0 
private boolean status=false;//默认车一开始没启动
private double maxSpeed;
public Car(String brand, double engineDisplacement, double maxSpeed) {
this.brand=brand;
this.engineDisplacement=engineDisplacement;
this.maxSpeed=maxSpeed;
}
public void start() {
status=true;
System.out.println("status:"+status+" speed:"+speed);
}
public void speedUp() {
if(status==true) {
if(speed+5<=maxSpeed)speed+=5;
else {
speed = maxSpeed; // 如果超过最高速度，设为最高速度
System.out.print("汽车已达最高时速，");
}
}
else System.out.print("汽车未启动，");
System.out.println("status:"+status+" speed:"+speed);
}
public void slowDown() {
if(status==true) {
if(speed>5)speed-=5;
else {
speed=0;
status=false;//如果汽车没有紧跟进行stop函数，状态依然要变成熄火
System.out.print("汽车已熄火，");
}
}
else System.out.print("汽车未启动，"); 
System.out.println("status:"+status+" speed:"+speed);
}
public void stop() {
if(speed==0) {status=false;
System.out.println("status:"+status+" speed:"+speed);
}else { 
System.out.println("请先减速至0再停车。"); 
} 
}
public static void main(String[] args) {
Car a=new Car("xioami",8000,90);
a.start();
for(int i=0;i<19;i++)
a.speedUp();
for(int i=0;i<10;i++)
a.slowDown();
a.stop();
for(int i=0;i<9;i++)
a.slowDown();
a.stop();
}
}
