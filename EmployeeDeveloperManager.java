class EmployeeInherit {
    String name;
    double salary;

    // Constructor
    EmployeeInherit(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

class Developer extends EmployeeInherit {
    // Constructor
    Developer(String name, double salary) {
        super(name, salary);
    }

    void code() {
        System.out.println(name + " is coding");
    }
}

class Manager extends EmployeeInherit {
    // Constructor
    Manager(String name, double salary) {
        super(name, salary);
    }

    void manageTeam() {
        System.out.println(name + " is managing the team");
    }

    public static void main(String[] args) {
        Developer dev = new Developer("Alice", 80000.0);
        dev.code();
        Manager mgr = new Manager("Bob", 100000.0);
        mgr.manageTeam();
    }
}