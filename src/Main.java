// COMP 360-01 Programming Languages, Fall 2026
// Project 3: Auditorium Check-In System
// Team: Kendall Lige and Taniyah Lockley

// Main class tests the Auditorium check-in system.
public class Main {

    public static void main(String[] args) {

        // 3 rows and 5 columns = 15 seats
        Auditorium auditorium = new Auditorium("12/05/2026", "2:00 PM", 3, 5);

        // Reserve seats until the auditorium is full, then try one more
        for (int i = 1; i <= 16; i++) {
            try {
                auditorium.StudentReserveSeat();
            } catch (NoSeatAvailable e) {
                System.out.println(e.getMessage());
                System.out.println("Meeting Date: " + e.getMeetingDate());
                System.out.println("Meeting Time: " + e.getMeetingTime());
                System.out.println();
            }
        }

        System.out.println("Is the auditorium full? " + auditorium.auditoriumFull());
        System.out.println();

        // Cancel a seat so it becomes available
        auditorium.cancelReservation(2, 3);
        System.out.println("Is the auditorium full? " + auditorium.auditoriumFull());
        System.out.println();

        // Reserve again, the canceled seat should be given out
        try {
            auditorium.StudentReserveSeat();
        } catch (NoSeatAvailable e) {
            System.out.println(e.getMessage());
            System.out.println("Meeting Date: " + e.getMeetingDate());
            System.out.println("Meeting Time: " + e.getMeetingTime());
        }
    }
}
