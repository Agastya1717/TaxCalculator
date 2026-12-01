package taxCalculator;
import java.util.Scanner;

public class CalculatorTest {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter your yearly salary: £");
        double yearlySalary = scanner.nextDouble();
        scanner.close();

        Calculator calculator = new Calculator(yearlySalary);
        System.out.println("Your tax deductions yearly will be: £" + calculator.calculateTax()); 
        System.out.println("Your National Insurance deductions yearly will be: £" + calculator.calculateNationalInsurance());
        System.out.println("Your total take home salary yearly will be: £" + (yearlySalary - calculator.calculateTax() - calculator.calculateNationalInsurance()));
    }
}
