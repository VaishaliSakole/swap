package newpolymorphism;

public class polymorphism {
private String name;
private int roll;
private int mark;
private String city;
public polymorphism(String name, int roll, int mark, String city) {
	super();
	this.name = name;
	this.roll = roll;
	this.mark = mark;
	this.city = city;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public int getRoll() {
	return roll;
}
public void setRoll(int roll) {
	this.roll = roll;
}
public int getMark() {
	return mark;
}
public void setMark(int mark) {
	this.mark = mark;
}
public String getCity() {
	return city;
}
public void setCity(String city) {
	this.city = city;

}

 void add(int a ,int b) {
System.out.println("addition="+a+b);
}
 void sub(int c,int d) {
	System.out.println("substraction="+(c-d));
}
 void multi(int e,int f) {
	System.out.println("multiplication="+e*f);
}
void div(int g,int k) {
	System.out.println("division="+g/k);
}
}

