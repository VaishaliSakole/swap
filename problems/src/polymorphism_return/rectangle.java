package polymorphism_return;

class rectangle extends shape {  
    private double length;  
    private double width;  

   
    public rectangle(double rs1, double rs2) {
		// TODO Auto-generated constructor stub
	}

	@Override  
    public double getArea() {  
        return length * width;  
    }

    @Override  
    public double getPerimeter() {  
        return 2 * (length + width);  
    }
}

