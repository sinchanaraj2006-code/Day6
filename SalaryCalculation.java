class SalaryCalculation {
    double calculateSalary(double basic) {
        return basic;
    }

    double calculateSalary(double basic, double bonus) {
        return basic + bonus;
    }

    public static void main(String[] args) {
        SalaryCalculation sc = new SalaryCalculation();
        System.out.println("Salary without bonus: $" + sc.calculateSalary(50000.0));
        System.out.println("Salary with bonus: $" + sc.calculateSalary(50000.0, 5000.0));
    }
}