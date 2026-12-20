package com.example.appointmentapp;

public class Appointment {
    private int id;
    private String clientName;
    private String phone;
    private String date;   // format yyyy-MM-dd
    private String time;   // format HH:mm
    private String reason;

    public Appointment(int id, String clientName, String phone,
                       String date, String time, String reason) {
        this.id = id;
        this.clientName = clientName;
        this.phone = phone;
        this.date = date;
        this.time = time;
        this.reason = reason;
    }

    public int getId() { return id; }
    public String getClientName() { return clientName; }
    public String getPhone() { return phone; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getReason() { return reason; }

    // Text shown for each row in the ListView
    @Override
    public String toString() {
        return date + " at " + time + "\n"
                + clientName + " (" + phone + ")\n"
                + reason;
    }
}