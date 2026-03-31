
import java.beans.*;

public class constraints {

    private int age;
    private VetoableChangeSupport support;


    public constraints() {
        support = new VetoableChangeSupport(this);
    }

    public int getAge() {
        return age;
    }

    public void setAge(int newAge) throws PropertyVetoException {
        int oldAge = this.age;

        support.fireVetoableChange("age", oldAge, newAge);

        this.age = newAge;
    }

    public void addVetoableChangeListener(VetoableChangeListener listener) {
        support.addVetoableChangeListener(listener);
    }

    // Main method
    public static void main(String[] args) {

        constraints p = new constraints();

        p.addVetoableChangeListener(evt -> {
            int newAge = (int) evt.getNewValue();

            if (newAge < 18) {
                throw new PropertyVetoException("Age must be 18+", evt);
            }
        });

        try {
            p.setAge(20);
            System.out.println("Age set to 20");

            p.setAge(15); // Will be rejected
        } catch (PropertyVetoException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}