public class pract19 {
    public static void main(String[] args) {
        overloading ov = new overloading("ajai");
        ov.display();

    }
}

class overloading {
    String name;
    int Age;

    overloading() {
        name = "unknown";
        Age = 23;
    }

    overloading(String name) {
        this.name = name;
        Age = 12;
    }

    overloading(String name, int Age) {
        this.name = name;
        this.Age = Age;

    }

    void display() {
        System.out.println(name);
        System.out.println(Age);

    }
}
