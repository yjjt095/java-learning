public class Student {
private String name;
private int age;
public Student() {
name="无名氏";
age=20;
}
public void setName(String name) {
this.name=name;
}
public String getName() {
return name;
}
public void setAge(int age) {
this.age=age;
}
public int getAge() {
return age;
}
public boolean isSameAge(Student s) {
if(this.age==s.age)return true;
else return false;
}
public static void main(String[] args) {
Student t=new Student();
Student s=new Student();
System.out.println("t的姓名："+t.getName());
t.setName("Tom"); // 调用 setName，不需要在打印中使用 
System.out.println("t的新姓名：" + t.getName()); // 打印当前的姓名 
System.out.println("t的年龄："+t.getAge());
System.out.println("t和s年龄相等："+t.isSameAge(s));
s.setAge(21); // 设置 s 的年龄 
System.out.println("s的新年龄：" + s.getAge()); // 打印当前的年龄
System.out.println("t和s年龄相等："+t.isSameAge(s));
}
}
