package hospital_appoinment;import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Appointment Class
class Appointment {
    String patientName;
    LocalDateTime dateTime;

    public Appointment(String patientName, LocalDateTime dateTime) {
        this.patientName = patientName;
        this.dateTime = dateTime;
    }

    public void display() {
        System.out.println("Patient Name: " + patientName);
        System.out.println("Appointment Time: " + dateTime);
        System.out.println("------------------------------");
    }
}

// Appointment Manager Class
class AppointmentManager {
    List<Appointment> appointments = new ArrayList<>();

    // Check appointment overlap
    public boolean isOverlapping(LocalDateTime newTime) {
        for (Appointment a : appointments) {
            if (a.dateTime.equals(newTime)) {
                return true;  // Same time → overlapping
            }
        }
        return false;
    }

    // Add appointment
    public void addAppointment(String name, LocalDateTime time) {
        if (isOverlapping(time)) {
            System.out.println("❌ Appointment slot already booked! Choose another time.");
        } else {
            appointments.add(new Appointment(name, time));
            System.out.println("✔ Appointment booked successfully!");
        }
    }

    // Display all appointments
    public void showAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments available.");
        } else {
            for (Appointment a : appointments) {
                a.display();
            }
        }
    }
}

