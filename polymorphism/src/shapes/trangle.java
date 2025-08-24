package shapes;

public class trangle extends shape {
	public trangle(double side1, double side2, double side3) {
		super();
		this.side1 = side1;
		this.side2 = side2;
		this.side3 = side3;
	}
	private double side1;
	private double side2;
	private double side3;

	@Override
	public double getArea() {
		double trangle=(side1+side2+side3)/2;
		return trangle;
	}
	@Override
	public double getPerimeter() {
		double ptrangle=side1+side2+side3;
		return ptrangle;
	}
	
}
