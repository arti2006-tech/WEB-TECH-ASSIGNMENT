
import java.io.Serializable;

public class beans implements Serializable {

    private String name;
    private int age;

    // Default constructor
    public beans() {}

    // Getter and Setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Main method (for testing)
    public static void main(String[] args) {
        beans p = new beans();
        p.setName("Arti");
        p.setAge(21);

        System.out.println("Name: " + p.getName());
        System.out.println("Age: " + p.getAge());
    }
}