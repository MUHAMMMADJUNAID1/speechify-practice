package Employee;

public class Manager extends Employee {
    private static final int STANDARD_BONUS_YEARS = 3;
    private static final double STANDARD_BONUS_PERCENTAGE = 0.1;
    private static final double ENHANCED_BONUS_PERCENTAGE = 0.2;

    private final double bonusAmount;

    public Manager(String name, double monthlySalary, int yearsOfService, double bonusAmount) throws IllegalAccessException {
        super(name, monthlySalary, yearsOfService);
        this.bonusAmount = bonusAmount;
    }

    @Override
    public double calculatePay() {
        return monthlySalary + bonusAmount;
    }

    @Override
    public double calculateBonus() {
        if (yearsOfExpeiance > STANDARD_BONUS_YEARS) {
            return monthlySalary * ENHANCED_BONUS_PERCENTAGE;
        }
        return monthlySalary * STANDARD_BONUS_PERCENTAGE;
    }

    @Override
    public String getReportDescription() {
        return String.format("Manager %s earned salary plus bonus: $%.2f", name, calculatePay());
    }
}