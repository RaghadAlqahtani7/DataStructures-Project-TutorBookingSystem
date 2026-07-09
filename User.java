
package M;




public abstract class User {
    
    private int id;
    private String name;
    private String email;
    
    private static int idCounter = 1000;

    public User(String name, String email) {
        this.id = idCounter++;
        this.name = name;
        this.email = email;
    }

    
    public abstract void displayInfo();
    
    
    public String getName() {
        return name;
    }
    
    public int getId() {
        return id;
    }
    
    public String getEmail() {
        return email;
    }
}
    

