package Employee;

public class Executive extends Employee {
    private static final double EXECUTIVE_BONUS_PERCENTAGE = 0.5;

    private final double bonusAmount;
    private final double commissionPerSale;
    private final int salesCount;

    public Executive(String name, double monthlySalary, int yearsOfService,
                     double bonusAmount, double commissionPerSale, int salesCount) throws IllegalAccessException {
        super(name, monthlySalary, yearsOfService);
        this.bonusAmount = bonusAmount;
        this.commissionPerSale = commissionPerSale;
        this.salesCount = salesCount;
    }

    @Override
    public double calculatePay() {
        return monthlySalary + bonusAmount + calculateCommission();
    }

    @Override
    public double calculateBonus() {
        return monthlySalary * EXECUTIVE_BONUS_PERCENTAGE;
    }

    @Override
    public String getReportDescription() {
        return String.format("Executive %s earned total compensation of $%.2f",
                name, calculatePay());
    }

    private double calculateCommission() {
        return commissionPerSale * salesCount;
    }
}
