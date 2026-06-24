package Employee;


import java.util.Map;

public class EmployeeFactory {

    public enum EmployeeType {
        ENGINEER, MANAGER, SALESPERSON, EXECUTIVE
    }

    public static Employee create(EmployeeType type, Map<String, Object> data) throws IllegalAccessException {
        String name = (String) data.get("name");
        double salary = (Double) data.get("salary");
        int years = (Integer) data.get("yearsOfService");

        return switch (type) {
            case ENGINEER -> new Engineer(name, salary, years);
            case MANAGER -> new Manager(name, salary, years, (Double) data.get("bonus"));
            case SALESPERSON -> new SalesPerson(name, salary, years,
                    (Double) data.get("commission"), (Integer) data.get("salesCount"));
            case EXECUTIVE -> new Executive(name, salary, years,
                    (Double) data.get("bonus"), (Double) data.get("commission"),
                    (Integer) data.get("salesCount"));
            default -> throw new IllegalArgumentException("Unknown employee type: " + type);
        };
    }
}