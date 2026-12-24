public class Complex {
private int realPart;
private int imaginPart;
public Complex() {
realPart=0;
imaginPart=0;
}
public Complex(int r,int i) {
realPart=r;
imaginPart=i;
}
public Complex complexAdd(Complex a) {
this.realPart=this.realPart+a.realPart;
this.imaginPart=this.imaginPart+a.imaginPart;
return this;
}
public static Complex complexAdd2(Complex a, Complex b) {
Complex c=new Complex();
c.realPart=a.realPart+b.realPart;
c.imaginPart=a.imaginPart+b.imaginPart;
return c;
}
public String toString() {
if (imaginPart >= 0) { 
return realPart + "+" + imaginPart + "*i"; 
} else { 
return realPart + ""+ imaginPart + "*i"; // 当imaginaryPart为负数时，不显示+号 
} 
}
public static void main(String[] args) {
Complex a=new Complex();
System.out.println(a.toString());
Complex b=new Complex(1,-2);
System.out.println(b.toString());
Complex c=new Complex(3,4);
c.complexAdd(b);
System.out.println(c.toString());
c=complexAdd2(b, b);
System.out.println(c.toString());
}
}
