import java.util.Random;
public class Cat {
    private String name;
    private int age;
    private int energy=100;
    private boolean playful = false; 
    private Random random = new Random();

    public Cat() {
        this.name = null;
        System.out.println("Meow !");
    }

    public Cat(String name) {
        this.name = name;
        System.out.println("Meow " + name + " !");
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

    public void setEnergy(int energy) {
        if (energy >= 0) {
            this.energy = Math.max(0, Math.min(energy, 100));;
        }
    }
    public int getEnergy() {
        return energy;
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

    public void hello(Object obj) {
        if (obj instanceof String) {
            System.out.println("Hello " + obj + (name != null ? ", I'm " + name + "!" : "!"));
        } else if (obj instanceof Integer) {
            int times = (Integer) obj;
            for (int i = 0; i < times; i++) {
                System.out.println("Hello" + (name != null ? ", I'm " + name + "!" : "!"));
            }
        }
    }

    public void eat(String food) {
        if (food.equalsIgnoreCase("Fish")) {
            System.out.println("Yum!");
            setEnergy(energy + 10);
        } else if (food.equalsIgnoreCase("Vegetable")) {
            System.out.println("Yuck!");
            setEnergy(energy - 10);
        } else {
            System.out.println("I can't eat this.");
        }
    }
    public void nap() {
        if (energy >= 25) {
            System.out.println("Zzz...");
            setEnergy(energy - 9);
        } else {
            System.out.println("I'm too tired... I need to rest!");
            setEnergy(50);
        }
    }
    private boolean checkPlayful() {
        if (playful) {
            int dice = random.nextInt(6) + 1;
            if (dice == 1) {
                System.out.println("I'm too playful for that... hic !");
                return false;
            }
        }
        return true;
    }
    public void befriend(Object other) {
        if (other instanceof Cat) {
            System.out.println("Let's play!");
            playful = true;
        } else if (other instanceof Dog) {
            Dog dog = (Dog) other;
            if (dog.getEnergy() >= 10) {
                dog.setEnergy(0);
                System.out.println("RUN AWAY !!!");
            } else {
                System.out.println("...");
            }
        } else {
            System.out.println("No way.");
        }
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
        Cat tom = new Cat("Tom");
        Dog spike = new Dog();
        tom.befriend(spike);
        tom.befriend("A random object");
        tom.befriend(new Cat("Whiskers"));
    }
}
class Dog {
    private int energy = 50;

    public int getEnergy() {
        return energy;
    }

    public void setEnergy(int energy) {
        this.energy = energy;
    }
}