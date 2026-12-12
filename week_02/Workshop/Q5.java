package Workshop;

class SuperAnimal {
    SuperAnimal() {
        System.out.println("Animal created");
    }
}

class SuperDog extends SuperAnimal {
    SuperDog() {
        super();
        System.out.println("Dog created");
    }
}
