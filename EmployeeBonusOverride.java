class EmployeeOverride {
    double calculateBonus() {
        return 1000.0; // default bonus
    }
}

class DeveloperOverride extends EmployeeOverride {
    @Override
    double calculateBonus() {
        return 2000.0;
    }
}

class ManagerOverride extends EmployeeOverride {
    @Override
    double calculateBonus() {
        return 3000.0;
    }
}

class EmployeeBonusDemo {
    public static void main(String[] args) {
        EmployeeOverride e1 = new DeveloperOverride();
        EmployeeOverride e2 = new ManagerOverride();

        System.out.println("Developer bonus: $" + e1.calculateBonus());
        System.out.println("Manager bonus: $" + e2.calculateBonus());
    }
}