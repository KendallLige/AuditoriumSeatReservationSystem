// COMP 360-01 Programming Languages, Fall 2026
// Project 3: Auditorium Check-In System
// Team: Kendall Lige and Taniyah Lockley
//
/*
This class keeps track of auditorium seats, allowing students to
reserve or cancel seats. It checks which seats are available and throws an
exception if the auditorium is full.
 */

public class Auditorium
{
    private String meetingDate;
    private String meetingTime;
    private int numRows;
    private int numCols;
    private boolean[][] seats;   // true means the seat is reserved

    // Sets the meeting date and time and creates the seating chart.
    // Every seat starts out empty (false).
    public Auditorium(String meetingDate, String meetingTime, int numRows, int numCols)
    {
        this.meetingDate = meetingDate;
        this.meetingTime = meetingTime;
        this.numRows = numRows;
        this.numCols = numCols;
        seats = new boolean[numRows][numCols];
    }

    // Returns true if there are no open seats left
    public boolean auditoriumFull()
    {
        for (int r = 0; r < numRows; r++)
        {
            for (int c = 0; c < numCols; c++)
            {
                if (!seats[r][c])
                {
                    return false;
                }
            }
        }
        return true;
    }

    // Reserves the first available seat. If all seats are taken, it throws an NoSeatAvailable exception.

    public void StudentReserveSeat() throws NoSeatAvailable
    {
        if (auditoriumFull())
        {
            throw new NoSeatAvailable(meetingDate, meetingTime);
        }

        for (int r = 0; r < numRows; r++)
        {
            for (int c = 0; c < numCols; c++)
            {
                if (!seats[r][c])
                {
                    seats[r][c] = true;
                    System.out.println("Seat reserved!");
                    System.out.println("Meeting date: " + meetingDate);
                    System.out.println("Meeting time: " + meetingTime);
                    System.out.println("Seat number: Row " + (r + 1) + ", Column " + (c + 1));
                    System.out.println();
                    return;
                }
            }
        }
    }

    // Cancels a reservation so that seat is open again.
    // Row and column are 1-based, like the seat numbers we print.
    public void cancelReservation(int row, int col)
    {
        if (row < 1 || row > numRows || col < 1 || col > numCols)
        {
            System.out.println("Row " + row + ", Column " + col + " is not a real seat.");
            System.out.println();
        }
        else if (!seats[row - 1][col - 1])
        {
            System.out.println("Row " + row + ", Column " + col + " was not reserved.");
            System.out.println();
        }
        else
        {
            seats[row - 1][col - 1] = false;
            System.out.println("Reservation canceled for Row " + row + ", Column " + col
                    + ". That seat is available again.");
            System.out.println();
        }
    }
}