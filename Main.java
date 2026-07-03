abstract class Animal {
    private String name; 
    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract void makeSound();

    public void eat() {
        System.out.println(name + " is eating.");
    }
}

class Dog extends Animal {

    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Woof Woof!");
    }
}

class Cat extends Animal {

    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Meow!");
    }
}

public class Main {
    public static void main(String[] args) {

        Animal dog = new Dog("Buddy");
        Animal cat = new Cat("Kitty");

        dog.eat();
        dog.makeSound();

        cat.eat();
        cat.makeSound();
    }
}