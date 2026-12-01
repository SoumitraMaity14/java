abstract class Dog {
    public abstract void getDog();

    public void dogSound() {
        System.out.println("Dog Sound...");
    }
}

class Cat extends Dog {
    @Override
    public void getDog() {
        System.out.println("cat sound...");
    }
}

interface Name {
    String name = "soumitra";
}

interface Age {
    int age = 27;
}

class Bio implements Name, Age {
    public void show() {
        System.out.println("Bio data:" + name + ":" + age);
    }
}

public class Day4 {
    public static void main(String[] args) {
        Dog dg = new Cat();
        dg.getDog();
        dg.dogSound();
        Bio b = new Bio();
        b.show();

    }

}
