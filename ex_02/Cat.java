public class Cat {

    String name;

    public Cat() {
        this.name = null;
        System.out.println("Meow !");
    }

    public Cat(String name) {
        this.name = name;
        if (name == null || name.isEmpty()) {
            System.out.println("Meow !");
        } else {
            System.out.println("Meow ! My name is " + name + "!");
        }
    }

    public static void main(String[] args) {
        Cat whiskers = new Cat("Whiskers");
        Cat anonymous = new Cat();
        System.out.println(whiskers.name);
        System.out.println(anonymous.name);
    }
}