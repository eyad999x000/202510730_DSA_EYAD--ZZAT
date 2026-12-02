public class Main {
    public static void main(String[] args) {
        Animal genericAnimal = new Animal("Generic Animal", 3);
        genericAnimal.displayInfo();
        genericAnimal.makeSound();

        System.out.println("--------------------");

        Dog myDog = new Dog("Rocky", 2, "German Shepherd");
        myDog.displayDogInfo();
        myDog.makeSound();
    }
}
