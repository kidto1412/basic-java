public class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    @Override
    public void sound() {
        System.out.println("Guk guk!");
        System.out.println(getName() + " says Woof Woof!");
    }
}
