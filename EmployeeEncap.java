class EmployeeEncap {
    private double salary;

    // Constructor
    EmployeeEncap(double salary) {
        setSalary(salary);
    }

    void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        } else {
            System.out.println("Salary cannot be negative");
        }
    }

    double getSalary() {
        return salary;
    }

    public static void main(String[] args) {
        EmployeeEncap emp = new EmployeeEncap(50000.0);
        System.out.println("Salary: $" + emp.getSalary());
        emp.setSalary(-1000.0); // invalid
        emp.setSalary(60000.0);
        System.out.println("New Salary: $" + emp.getSalary());
    }
}