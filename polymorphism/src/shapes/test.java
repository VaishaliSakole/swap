package shapes;

public class test {

	public static void main(String[] args) {
		double length=2;
		double width=5;
		rectangle r=new rectangle(length,width);
		double tranglearea=r.getArea();
		double ptranglearea=r.getPerimeter();
		System.out.println("getarea="+tranglearea);
		System.out.println("getparameter="+ptranglearea);
	
		double side1=10;
		double side2=20;
		double side3=30;
	
	
	trangle t=new trangle(side1,side2,side3) ;
			double trangle=t.getArea();
			double prtangle=t.getPerimeter();
			System.out.println("trangel="+trangle);
			System.out.println("prtrangle="+prtangle);
			
			
			double radius=2;
			circle c=new circle(radius);
			double circle=c.getArea();
			double prcircle=c.getPerimeter();
			System.out.println("circle="+circle);
			System.out.println("prcircle="+prcircle);
	}
}
