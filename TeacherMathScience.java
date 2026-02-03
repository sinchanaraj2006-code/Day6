class Teacher {
    String name;

    // Constructor
    Teacher(String name) {
        this.name = name;
    }

    void teach() {
        System.out.println(name + " is teaching");
    }
}

class MathTeacher extends Teacher {
    // Constructor
    MathTeacher(String name) {
        super(name);
    }

    void solveEquation() {
        System.out.println(name + " is solving equations");
    }
}

class ScienceTeacher extends Teacher {
    // Constructor
    ScienceTeacher(String name) {
        super(name);
    }

    void conductExperiment() {
        System.out.println(name + " is conducting experiments");
    }

    public static void main(String[] args) {
        MathTeacher math = new MathTeacher("Mr. Smith");
        math.teach();
        math.solveEquation();

        ScienceTeacher science = new ScienceTeacher("Ms. Johnson");
        science.teach();
        science.conductExperiment();
    }
}