package M;

public class LLQueue<E> {

    protected Node<E> front;
    protected Node<E> rear;
    protected int size;

    public LLQueue() {
        front = null;
        rear = null;
        size = 0;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public E first() {
        if (isEmpty()) {
            return null;
        }
        return front.getElement();
    }

    public void enqueue(E elem) {
        Node<E> newest = new Node<E>(elem, null);
        if (isEmpty()) {
            front = newest;
        } else {
            rear.setNext(newest);
        }
        rear = newest;
        size++;
    }

    public E dequeue() {
        if (isEmpty()) {
            return null;
        }
        E answer = front.getElement();
        front = front.getNext();
        size--;
        if (size == 0) {
            rear = null;
        }
        return answer;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        Node<E> current = front;
        while (current != null) {
            System.out.println(current.getElement().toString());
            current = current.getNext();
        }
    }

    public void displayBookingsByStudent(String studentName) {
        if (isEmpty()) {
            System.out.println("No bookings in the queue.");
            return;
        }

        boolean found = false;
        int s = size();
        System.out.println("\n========== Bookings for Student: " + studentName + " ==========");

        for (int i = 0; i < s; i++) {
            Booking booking = (Booking) dequeue();
            if (booking.getStudent().getName().equals(studentName)) {
                booking.display();
                System.out.println("----------------------------------");
                found = true;
            }
            enqueue((E) booking);
        }

        if (!found) {
            System.out.println("No bookings found for student: " + studentName);
        }
        System.out.println("===============================================");
    }

    public Booking findBookingByStudent(String studentName) {
        if (isEmpty()) {
            return null;
        }

        int s = size();
        Booking foundBooking = null;

        for (int i = 0; i < s; i++) {
            Booking booking = (Booking) dequeue();
            if (booking.getStudent().getName().equals(studentName) && foundBooking == null) {
                foundBooking = booking;
            }
            enqueue((E) booking);
        }

        return foundBooking;
    }

    public Booking findBookingById(int bookingId) {

        int s = size();
        Booking booking = null;
        for (int i = 0; i < s; i++) {
            Booking ele = (Booking) dequeue();
            if (ele.getBookingId() == bookingId) {
                booking = ele;
            }

            enqueue((E) ele);
        }
        return booking;

    }

    public int countBookingsByTutor(int tutorId) {
        if (isEmpty()) {
            return 0;
        }

        int count = 0;
        int s = size();

        for (int i = 0; i < s; i++) {
            Booking booking = (Booking) dequeue();
            if (booking.getTutor().getId() == tutorId) {
                count++;
            }
            enqueue((E) booking);
        }

        return count;
    }

    public void displayNextBooking() {
        if (isEmpty()) {
            System.out.println("No bookings in the queue.");
        } else {
            Booking booking = (Booking) first();
            System.out.println("The next booking to be processed:");
            booking.display();
        }
    }

    public int countBookingsBySubject(String subject) {
        if (isEmpty()) {
            return 0;
        }

        int count = 0;
        int s = size();

        for (int i = 0; i < s; i++) {
            Booking booking = (Booking) dequeue();
            if (booking.getTutor().getSubject().equals(subject)) {
                count++;
            }
            enqueue((E) booking);
        }

        return count;
    }

}
