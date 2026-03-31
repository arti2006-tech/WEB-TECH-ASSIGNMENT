import java.beans.*;
//import beans.Person;

public class beansinfo extends SimpleBeanInfo {

    @Override
    public PropertyDescriptor[] getPropertyDescriptors() {
        try {
            PropertyDescriptor name = new PropertyDescriptor("name", beans.class);
            PropertyDescriptor age = new PropertyDescriptor("age", beans.class);

            return new PropertyDescriptor[]{name, age};
        } catch (IntrospectionException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Main method (for testing)
    public static void main(String[] args) throws Exception {
        BeanInfo info = Introspector.getBeanInfo(beans.class);

        for (PropertyDescriptor pd : info.getPropertyDescriptors()) {
            System.out.println("Property: " + pd.getName());
        }
    }
}