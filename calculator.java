package CalcADT;

import java.util.ArrayList;
import java.util.List;

public class calculator implements calcADT{
	
	private List<String> data = new ArrayList<>();
	
	public double add(double a, double b) {
		double result = a + b;
		data.add(a + " + " + b + " = " + result);
		System.out.println("The result is "+ result);
		return result;
	}
	
	public double subtract(double a, double b) {
		double result = a - b;
		data.add(a + " - " + b + " = " + result);
		System.out.println("The result is "+ result);
		return result;
	}
	
	public double multiply(double a, double b) {
		double result = a * b;
		data.add(a + " * " + b + " = " + result);
		System.out.println("The result is "+ result);
		return result;
	}
	
	public double divide(double a, double b) {
		
		if (b == 0) { 
		   System.out.println("Error: Cannot divide by zero!");
		   data.add(a + " / " + b + " = ERROR (division by zero)");
		   return Double.NaN;
	 }

		double result = a / b;
		data.add(a + " / " + b + " = " + result);
		System.out.println("The result is "+ result);
		return result;
	}
	
	public double square(double a) {
		double result = a * a;
		data.add(a + " squared " + " = " + result);
		System.out.println("The result is "+ result);
		return result;
	}
	
	public void viewHistory() {
		if (data.size() == 0) {
			System.out.println("EMPTY");
			} else {
			for (String value: data) {
				System.out.println(value);
			}
		}
	}
	
	public void clearHistory() {
		System.out.println("History cleared");
		data.clear();
		
	}
}

