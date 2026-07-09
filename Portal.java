package M;

import java.util.Scanner;

public class Portal {

    private SinglyLinkedList<Tutor> tutors;
    private LLQueue<Booking> bookings;

    private String name;
    private Scanner input;

    public Portal(String name) {
        this.name = name;
        input = new Scanner(System.in);
        tutors = new SinglyLinkedList<Tutor>();
        bookings = new LLQueue<>();
    }

    public void menu() {
        System.out.print("\n"
                + "1.  Register New Tutor\n"
                + "2.  Book Tutoring Session\n"
                + "3.  Display All Tutors\n"
                + "4.  Display Booking Queue\n"
                + "5.  Search Tutor by ID\n"
                + "6.  Find Tutors by Subject\n"
                + "7.  Display Available Tutors\n"
                + "8.  Process Next Booking\n"
                + "9.  Display Next Booking\n"
                + "10. Count Bookings by Tutor\n"
                + "11. Remove Tutor\n"
                + "12. Count Tutors by Subject\n"
                + "13. Search Tutor by Name\n"
                + "14. Count Available Tutors\n"
                + "15. Count Bookings by Subject\n"
                + "16. Display Bookings by Student\n"
                + "17. Find Booking by Student\n"
                + "18. Exit\n"
                + ">> ");
    }

    public void registerTutor() {

        input.nextLine();
        System.out.println("--- Register New Tutor ---");

        System.out.print("Enter Tutor Name: ");
        String tutorName = input.nextLine();

        System.out.print("Enter Subject: ");
        String subject = input.nextLine();

        System.out.print("Enter Email: ");
        String email = input.nextLine();

        System.out.print("Enter Hourly Rate (SR): ");
        double rate = input.nextDouble();

        Tutor t = new Tutor(tutorName, subject, email, rate);
        tutors.addLast(t);

        System.out.println("Tutor registered successfully!");
        t.displayInfo();
    }

    public void bookSession() {

        input.nextLine();
        System.out.println("\n--- Book Tutoring Session ---");

        if (tutors.isEmpty()) {
            System.out.println("No tutors available!");
            return;
        }

        displayAvailableTutors();

        System.out.print("Enter Student Name: ");
        String studentName = input.nextLine();

        System.out.print("Enter Student Email: ");
        String studentEmail = input.nextLine();

        System.out.print("Enter Tutor ID: ");
        int tutorId = input.nextInt();
        input.nextLine();

        Tutor tutor = tutors.searchTutorById(tutorId);
        if (tutor == null) {
            System.out.println("Error: Tutor not found!");
            return;
        }

        if (!tutor.isAvailable()) {
            System.out.println("Error: Tutor is currently busy!");
            return;
        }

        System.out.print("Enter Booking Date (YYYY-MM-DD): ");
        String date = input.nextLine();

        System.out.print("Enter Booking Time (HH:MM): ");
        String time = input.nextLine();

        Booking booking = new Booking(studentName, studentEmail, tutor, date, time);
        bookings.enqueue(booking);

        System.out.println("");
        System.out.println("Booking created successfully!");
        booking.display();
        System.out.println("----------------------------------");
    }

    public void displayTutors() {

        System.out.println("");
        System.out.println("========== ALL TUTORS ==========");
        if (tutors.isEmpty()) {
            System.out.println("No tutors registered yet.");
        } else {
            tutors.display();
        }
        System.out.println("=================================");
    }

    public void displayBookingQueue() {

        System.out.println("");
        System.out.println("========== BOOKING QUEUE ==========");
        if (bookings.isEmpty()) {
            System.out.println("No bookings in the queue.");
        } else {
            bookings.display();
        }
        System.out.println("====================================");
    }

    public void searchTutor() {

        System.out.print("Enter Tutor ID: ");
        int id = input.nextInt();

        Tutor tutor = tutors.searchTutorById(id);
        if (tutor == null) {
            System.out.println("Tutor not found!");
            return;
        }

        System.out.println("");
        System.out.println("--- Tutor Found ---");
        tutor.display();
    }

    public void findTutorsBySubject() {

        System.out.println("");
        System.out.print("Enter Subject: ");
        String subject = input.next();

        tutors.findTutorsBySubject(subject);
    }

    public void displayAvailableTutors() {

        tutors.displayAvailableTutors();
    }

    public void processNextBooking() {

        if (bookings.isEmpty()) {
            System.out.println("No bookings to process.");
            return;
        }

        System.out.println("--- Processing Next Booking ---");
        Booking booking = bookings.dequeue();

        System.out.println("Booking processed:");
        booking.display();
        System.out.println("Session confirmed!");
        System.out.println("------------------------------------");
    }

    public void displayNextBooking() {

        bookings.displayNextBooking();
    }

    public void countBookingsByTutor() {

        System.out.print("Enter Tutor ID: ");
        int tutorId = input.nextInt();

        int count = bookings.countBookingsByTutor(tutorId);
        System.out.println("Number of bookings for Tutor ID " + tutorId + ": " + count);
    }

    public void removeTutor() {

        System.out.print("Enter Tutor ID: ");
        int id = input.nextInt();

        Tutor tutor = tutors.searchTutorById(id);
        if (tutor == null) {
            System.out.println("Tutor not found!");
            return;
        }

        tutors.remove(tutor);
        System.out.println("Tutor removed successfully!");
        System.out.println("Removed: " + tutor.getTutorName());
    }

    public void countTutorsBySubject() {

        input.nextLine();
        System.out.print("Enter Subject: ");
        String subject = input.nextLine();

        int count = tutors.countTutorsBySubject(subject);
        System.out.println("Number of tutors teaching " + subject + ": " + count);
    }

    public void searchTutorByName() {

        System.out.println("");
        System.out.print("Enter Tutor Name: ");
        String name = input.nextLine();

        Tutor tutor = tutors.searchTutorByName(name);
        if (tutor == null) {
            System.out.println("Tutor not found!");
            return;
        }

        System.out.println("");
        System.out.println("--- Tutor Found ---");
        tutor.display();
    }

    public void countAvailableTutors() {

        int count = tutors.countAvailableTutors();
        System.out.println("");
        System.out.println("Number of available tutors: " + count);
    }

    public void countBookingsBySubject() {

        input.nextLine();
        System.out.print("Enter Subject: ");
        String subject = input.nextLine();

        int count = bookings.countBookingsBySubject(subject);
        System.out.println("Number of bookings for " + subject + ": " + count);
    }

    public void displayBookingsByStudent() {

        input.nextLine();
        System.out.print("Enter Student Name: ");
        String studentName = input.nextLine();

        bookings.displayBookingsByStudent(studentName);
    }

    public void findBookingByStudent() {

        input.nextLine();
        System.out.print("Enter Student Name: ");
        String studentName = input.nextLine();

        Booking booking = bookings.findBookingByStudent(studentName);
        if (booking == null) {
            System.out.println("Booking not found!");
            return;
        }

        System.out.println("--- Booking Found ---");
        booking.display();
    }

}
