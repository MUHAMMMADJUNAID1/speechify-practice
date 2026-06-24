package Employee;

public class SalesPerson extends Employee {
    private final double commissionPerSale;
    private final int salesCount;

    public SalesPerson(String name, double monthlySalary, int yearsOfService,
                       double commissionPerSale, int salesCount) throws IllegalAccessException {
        super(name, monthlySalary, yearsOfService);
        this.commissionPerSale = commissionPerSale;
        this.salesCount = salesCount;
    }

    @Override
    public double calculatePay() {
        return monthlySalary + calculateCommission();
    }

    @Override
    public double calculateBonus() {
        return 0; // Salespeople get commission, not bonuses
    }

    @Override
    public String getReportDescription() {
        return String.format("Salesperson %s earned salary plus commission: $%.2f",
                name, calculatePay());
    }

    private double calculateCommission() {
        return commissionPerSale * salesCount;
    }
}
