import java.beans.*;

public class bound {

    private String name;
    private PropertyChangeSupport support;

    public bound() {
        support = new PropertyChangeSupport(this);
    }

    public String getName() {
        return name;
    }

    public void setName(String newName) {
        String oldName = this.name;
        this.name = newName;
        support.firePropertyChange("name", oldName, newName);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }

    // Main method
    public static void main(String[] args) {
        bound p = new bound();

        p.addPropertyChangeListener(evt -> {
            System.out.println("Changed: " + evt.getOldValue() + " → " + evt.getNewValue());
        });

        p.setName("Arti");
        p.setName("Riya");
    }
}