
package M;


public class Subject {
    
    private String name;
    private String description;

    public Subject(String name, String description) {
        this.name = name;
        this.description = description;
    }
    
    public String getName() {
        return name;
    }
    
    public void display() {
        System.out.println("Subject: " + name);
        System.out.println("Description: " + description);
    }
    
    @Override
    public String toString() {
        return "Subject: " + name;
    }
}