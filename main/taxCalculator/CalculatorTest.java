package taxCalculator;
import java.util.Scanner;

public class CalculatorTest {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter your yearly salary:");
        double yearlySalary = scanner.nextDouble();
        scanner.close();

        Calculator calculator = new Calculator(yearlySalary);
        System.out.println("Your income after tax would be: " + calculator.calculateTax()); 
    }
}
