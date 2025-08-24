package shapes;

public class circle extends shape {
	private double r;

	public circle(double r) {
		
		super();
		this.r = r;
	}

@Override
	public double getArea() {
		double area=3.14*r*r;
		return area;
	}

@Override
	public double getPerimeter() {
		double parameter=3.14*r*r;
		return parameter;
	}
	
	
	
}

