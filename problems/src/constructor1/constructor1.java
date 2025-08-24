package constructor1;

public class constructor1 {
 int roll;
 String name;
 int age;
int weight;
 
 
 constructor1(int r){
	 roll=r;
	 System.out.println(roll);
 }
 constructor1(int r,String n){
	 roll=r;
	 name=n;
	 System.out.println(roll+name);
 }
 constructor1(int r,String n,int a,int w) {
	 roll=r;
	 name=n;
	 age=a;
	 weight=w;
	 
	 System.out.println(roll+name+age+weight);
	 
 }
}
