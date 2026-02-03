class Employee {
    String name;
    double basicSalary;

    // Constructor
    Employee(String name, double basicSalary) {
        this.name = name;
        this.basicSalary = basicSalary;
    }

    double calculateGrossSalary() {
        double hra = 0.20 * basicSalary;
        double da = 0.10 * basicSalary;
        return basicSalary + hra + da;
    }

    void displaySalary() {
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: $" + basicSalary);
        System.out.println("Gross Salary: $" + calculateGrossSalary());
    }

    public static void main(String[] args) {
        Employee emp = new Employee("Jane Smith", 50000.0);
        emp.displaySalary();
    }
}