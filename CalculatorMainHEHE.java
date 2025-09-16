package Main;
import CalcADT.calculator;
import CalcADT.calcADT;
import java.util.Scanner;

public class CalculatorMainHEHE {
	
	static int choice;

	public static void main(String[] args) {
		
		calcADT calc = new calculator();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Input num 1: ");
		while(!sc.hasNextDouble()) {
			System.out.println("Invalid input. Please enter a number: ");
			sc.next();
		}
		double num1 = sc.nextDouble();
		System.out.println("Input num 2: ");
		while(!sc.hasNextDouble()) {
			System.out.println("Invalid input. Please enter a number: ");
			sc.next();
		}
		double num2 = sc.nextDouble();
		
		while(choice != 8) {
			
			System.out.println("--------Choose operation--------");
			System.out.println("1. Add");
			System.out.println("2. Subtract");
			System.out.println("3. Multiply");
			System.out.println("4. Divide");
			System.out.println("5. Square a number");
			System.out.println("6. View history");
			System.out.println("7. Clear history");
			System.out.println("8. Exit");
			
			while(!sc.hasNextInt()) {
				System.out.println("Invalid input. Please choose operation: ");
				sc.next();
			}
			choice = sc.nextInt();
			
			switch(choice) {
				case 1:
					calc.add(num1, num2);
					break;
				case 2:
					calc.subtract(num1, num2);
					break;
				case 3:
					calc.multiply(num1, num2);
					break;
				case 4:
					calc.divide(num1, num2);
					break;
				case 5:
					calc.square(num1);
					break;
				case 6:
					calc.viewHistory();
					break;
				case 7:
					calc.clearHistory();
					break;
				case 8:
					System.out.println("Goodbye HEHEHE");
					break;
			}
		}

	}

}
