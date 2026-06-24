package Employee;

import javax.print.attribute.standard.Finishings;

public abstract class Employee {
       protected  final String name;
       protected final double monthlySalary;
       protected  final int yearsOfExpeiance;

       protected   Employee(String name, double monthlySalary, int yearsOfExpeiance) throws IllegalAccessException {
           if(name == null || name.trim().isEmpty()){
               throw  new RuntimeException("Name cannot be empty");
           }
           if(monthlySalary < 0) {
               throw new IllegalAccessException("Salary cannot be negative");
           }

           this.name = name;
           this.monthlySalary = monthlySalary;
           this.yearsOfExpeiance = yearsOfExpeiance;
       }

       public  abstract  double calculatePay();
       public  abstract  double calculateBonus();
       public  abstract  String getReportDescription();

    public String getName() {
        return name;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public int getYearsOfExpeiance() {
        return yearsOfExpeiance;
    }
}
