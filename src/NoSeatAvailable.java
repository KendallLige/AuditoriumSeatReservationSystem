// COMP 360-01 Programming Languages, Fall 2026
// Project 3: Auditorium Check-In System
// Team: Kendall Lige and Taniyah Lockley
//
/*
This custom exception is used when a student tries to reserve a
seat but the auditorium is already full.
 */

public class NoSeatAvailable extends Exception
{
    private String meetingDate;
    private String meetingTime;

    // Stores the meeting date and time so they can be displayed in the exception message later.
    public NoSeatAvailable(String meetingDate, String meetingTime)
    {
        super("No Seat Available");
        this.meetingDate = meetingDate;
        this.meetingTime = meetingTime;
    }

    public String getMeetingDate()
    {
        return meetingDate;
    }

    public String getMeetingTime()
    {
        return meetingTime;
    }
}