class AnimalOverride {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class DogOverride extends AnimalOverride {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class CatOverride extends AnimalOverride {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

class AnimalSoundDemo {
    public static void main(String[] args) {
        AnimalOverride a1 = new DogOverride();
        AnimalOverride a2 = new CatOverride();

        a1.sound(); // Dog barks
        a2.sound(); // Cat meows
    }
}