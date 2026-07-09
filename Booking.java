
package M;



public class Booking {
    private static int idCounter = 500;

    private int bookingId;
    private Student student; 
    private Tutor tutor;    
    private String bookingDate;
    private String bookingTime;
    private double sessionCost;

    // Fixed constructor with proper parameters
    public Booking(String studentName, String studentEmail, Tutor tutor, String date, String time) {
        this.bookingId = ++idCounter;
        this.student = new Student(studentName, studentEmail);  // Create student object
        this.tutor = tutor;
        this.bookingDate = date;
        this.bookingTime = time;

        this.sessionCost = tutor.getHourlyRate();
        double discount = student.calculateDiscount(sessionCost);
        this.sessionCost = sessionCost - discount;
    }

    public int getBookingId() {
        return bookingId;
    }
    
    public Student getStudent() {
        return student;
    }
    
    public Tutor getTutor() {
        return tutor;
    }
    
    public String getBookingDate() {
        return bookingDate;
    }

    public void display() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("----------------------------------");
        System.out.print("Student: "); student.displayInfo();
        System.out.println("----------------------------------");
        System.out.print("Tutor: "); tutor.displayInfo();
        System.out.println("----------------------------------");
        System.out.println("Date: " + bookingDate);
        System.out.println("Time: " + bookingTime);
        System.out.println("Final Cost (with discount): SR " + sessionCost);
    }

    @Override
    public String toString() {
        return "Booking{" + "bookingId=" + bookingId + ", student=" + 
                student + ", tutor=" + tutor + ", bookingDate=" + bookingDate +
                ", bookingTime=" + bookingTime + ", sessionCost=" + sessionCost + '}';
    }

  
}
