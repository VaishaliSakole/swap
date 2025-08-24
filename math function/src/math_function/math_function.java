package math_function;

public class math_function {

	public static void main(String[] args) {


		
		System.out.println("abs="+Math.abs(-5));
        System.out.println("max="+Math.max(5, 10));
        System.out.println("min="+Math.min(5, 10));

        // Trigonometric functions
        System.out.println("sin+"+Math.sin(Math.PI / 2));
        System.out.println("cos="+Math.cos(0));
        System.out.println("tan="+Math.tan(Math.PI / 4));

        // Exponential and logarithmic functions
        System.out.println("exp="+Math.exp(1));
        System.out.println("log="+Math.log(Math.E));
        System.out.println("log10="+Math.log10(10));

        // Power and root functions
        System.out.println("pow="+Math.pow(2, 3));
        System.out.println("sqrt="+Math.sqrt(25));

        // Rounding and remainder functions
        System.out.println("ceil="+Math.ceil(4.7));
        System.out.println("floor="+Math.floor(4.7));
        System.out.println("round="+Math.round(4.7));

        // Random number generation
        System.out.println("random="+Math.random());
	}
}
