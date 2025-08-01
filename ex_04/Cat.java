public class Cat {
    private String name;
    private int age;

    public Cat() {
        this.name = null;
        System.out.println("Meow !");
    }

    public Cat(String name, int age) {
        this.name = name;
        this.age = age;
        if (name == null || name.isEmpty()) {
            System.out.println("Meow !");
        } else {
            System.out.println("Meow " + name + " !");
        }
    }

    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        }
    }
    public void status() {
        if (age == 0) System.out.println("Unborn Cat");
        else if (age == 1 || age == 2) System.out.println("Kitten");
        else if (age >= 3 && age <= 10) System.out.println("Adult Cat");
        else if (age >= 11 && age <= 13) System.out.println("Old Cat");
        else System.out.println("Impossible Cat");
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
        Cat luna = new Cat("Luna", 2);
        luna.status(); 

    }
}