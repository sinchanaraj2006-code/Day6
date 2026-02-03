class Voter {
    private int age;

    // Constructor
    Voter(int age) {
        setAge(age);
    }

    void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Age must be positive");
        }
    }

    boolean isEligible() {
        return age >= 18;
    }

    public static void main(String[] args) {
        Voter voter = new Voter(20);
        System.out.println("Eligible: " + voter.isEligible());
        voter.setAge(16);
        System.out.println("Eligible: " + voter.isEligible());
    }
}