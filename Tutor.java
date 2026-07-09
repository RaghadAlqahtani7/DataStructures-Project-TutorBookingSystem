
package M;



public class Tutor extends User {
    

    private static int idCounter = 100;

    private int tutorId;
    private String tutorName;
    private String subject;
    private String email;
    private boolean available;
    private double hourlyRate;

    // Constructor matching Portal usage
    public Tutor(String tutorName, String subject, String email, double hourlyRate) {
        super(tutorName, email);
        this.tutorId = ++idCounter;
        this.tutorName = tutorName;
        this.subject = subject;
        this.email = email;
        this.hourlyRate = hourlyRate;
        this.available = true;  // New tutors are available by default
    }


  

    public int getTutorId() {
        return tutorId;
    }

    public String getTutorName() {
        return tutorName;
    }

    public String getSubject() {
        return subject;
    }

    public String getEmail() {
        return email;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void display() {
        System.out.println("Tutor ID: " + tutorId);
        System.out.println("Name: " + tutorName);
        System.out.println("Subject: " + subject);
        System.out.println("Email: " + email);
        System.out.println("Hourly Rate:  " + hourlyRate+" SR");
        System.out.println("Status: " + (available ? "Available" : "Busy"));
    }

    @Override
    public String toString() {
        return "Tutor{" + "tutorId=" + tutorId + ", tutorName=" + tutorName 
                + ", subject=" + subject + ", email=" + email + ", available=" + available + ", hourlyRate=" + hourlyRate + '}';
    }

    @Override
    public void displayInfo() {
        display();  // Call the existing display method
    }
}
