public class AnimalDemo {
    public static void main(String[] args) {
        Animal[] animals = new Animal[4];

        animals[0] = new Dog("Buddy", 3, 10.5);
        animals[1] = new Blowfish("Nemo", 1, 0.2);
        animals[2] = new Pigeon("Charlie", 2, 0.3, "Gray", "Rock Pigeon");
        animals[3] = new Mammal("Lion", 5, 200.0);

        for (Animal animal : animals) {
            System.out.println(animal);
            animal.eat();
            animal.getVoice();

            switch (animal) {
                case Mammal mammal -> mammal.run();
                case Fish fish -> fish.swim();
                case Bird bird -> bird.fly();
                default -> {
                }
            }

            switch (animal) {
                case Dog dog -> dog.fetch();
                case Blowfish blowfish -> blowfish.puff();
                case Pigeon pigeon -> pigeon.fly();
                default -> {
                }
            }

            System.out.println();
        }
    }
}

