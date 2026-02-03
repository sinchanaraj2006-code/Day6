abstract class AnimalAbstract {
    abstract void sound();

    void eat() {
        System.out.println("Animal eats food");
    }
}

class DogAbstract extends AnimalAbstract {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class CatAbstract extends AnimalAbstract {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

class AnimalDemo {
    public static void main(String[] args) {
        AnimalAbstract dog = new DogAbstract();
        AnimalAbstract cat = new CatAbstract();

        dog.eat();
        dog.sound();

        cat.eat();
        cat.sound();
    }
}