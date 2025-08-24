package shapes;

public class rectangle extends shape{
	
private double  length;
private double width;
public rectangle(double length, double width) {
	super();

	this.length = length;
	this.width = width;
}	
@Override
	public double getArea() {
		double trangle=width*length;
		return trangle;
	
}
@Override
public double getPerimeter() {
	double ptrangle=(width+length);
	return ptrangle;
}

}