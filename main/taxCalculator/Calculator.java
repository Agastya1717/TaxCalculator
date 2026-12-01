package taxCalculator;

public class Calculator {

    private double yearlySalary;

    public Calculator(double yearlySalary) {
        this.yearlySalary = yearlySalary;   
    }

    public double calculateTax() {
        if(yearlySalary <= 12570) {
            return 0;
        }
        if(yearlySalary >= 12571 && yearlySalary <= 50270) {
            double taxableAmount = yearlySalary - 12570;
            return (taxableAmount * 0.2);
        }
        if(yearlySalary >= 50271 && yearlySalary <125140) {
            double taxableAmount = yearlySalary - 12570;
            return ((50270 - 12570) * 0.2) + ((taxableAmount - (50270 - 12570)) * 0.4);
        }
        if(yearlySalary >= 125140) {
            double taxableAmount = yearlySalary - 12570;
            return ((50270 - 12570) * 0.2) + ((125140 - 50270) * 0.4) + ((taxableAmount - (125140 - 12570)) * 0.45);
        }
        else{
            return 0;
        }
    }

    public double calculateNationalInsurance() {
        if(yearlySalary <= 12576) {
            return 0;
        }
        if(yearlySalary >= 12577 && yearlySalary <= 50268) {
            double NIdeductableAmount = yearlySalary - 12576;
            return (NIdeductableAmount * 0.08);
        }
        if(yearlySalary >= 50269) {
            double NIdeductableAmount = yearlySalary - 12576;
            return ((50268 - 12576) * 0.08) + ((NIdeductableAmount - (50268 - 12576)) * 0.02);
        }
        else{
            return 0;
        }
    }

}
