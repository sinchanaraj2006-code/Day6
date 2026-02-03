abstract class EmployeeAbstract {
    abstract double calculateSalary();
}

class FullTimeEmployee extends EmployeeAbstract {
    double monthlySalary = 5000.0;

    @Override
    double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends EmployeeAbstract {
    double hourlyRate = 20.0;
    int hoursWorked = 160;

    @Override
    double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
}

class EmployeeSalaryDemo {
    public static void main(String[] args) {
        EmployeeAbstract fullTime = new FullTimeEmployee();
        EmployeeAbstract partTime = new PartTimeEmployee();

        System.out.println("Full-time salary: $" + fullTime.calculateSalary());
        System.out.println("Part-time salary: $" + partTime.calculateSalary());
    }
}