
package M;


public class Student extends User implements Discountable {

    public Student(String name, String email) {
        super(name, email); 
    }
    
    @Override
    public double calculateDiscount(double originalPrice) {
       
        return originalPrice * 0.10; 
    }

    @Override
    public void displayInfo() {
        System.out.println("Student ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
    }
    
    @Override
    public String toString() {
        return "Student ID: " + getId() + " | Name: " + getName();
    }
}
