package Employee;

public class Engineer extends Employee {
    private  static final int BONUS_ELEGIBILITY_YEARS = 5;
    private  static  final  double BONUS_PERCENTAGE = 0.1;

    public Engineer(String name, double monthlySalary, int yearsOfExpeiance) throws IllegalAccessException {
        super(name, monthlySalary, yearsOfExpeiance);
    }

    @Override
    public  double calculatePay() {
        return  monthlySalary;
    }

    @Override
    public double calculateBonus() {
        if(yearsOfExpeiance > BONUS_ELEGIBILITY_YEARS){
            return  monthlySalary * BONUS_PERCENTAGE;
        }
        return  0;
    }

    @Override
    public  String getReportDescription() {
        return String.format("Engineer %s earned a salary of $%.2f", name, calculatePay());
    }
}
