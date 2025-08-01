public class Cat {
    private String name;

    public Cat() {
        this.name = null;
        System.out.println("Meow !");
    }

    public Cat(String name) {
        this.name = name;
        if (name == null || name.isEmpty()) {
            System.out.println("Meow !");
        } else {
            System.out.println("Meow " + name + " !");
        }
    }

    public String getName() {
        return name;
    }
@Override
@SuppressWarnings("removal")
protected void finalize() throws Throwable {
    try {
        if (name != null) {
            System.out.println("Bye " + name + " !");
        } else {
            System.out.println("Bye !");
        }
    } finally {
        super.finalize();
    }
}

    public static void main(String[] args) {
        Cat luna = new Cat("Luna");
    Cat anonymous = new Cat();
    Cat simba = new Cat("Simba");
    simba = null;
    System.gc(); // Force GC (non garanti)
    System.out.println(luna.getName());      // Luna
    System.out.println(anonymous.getName()); // null

    }
}