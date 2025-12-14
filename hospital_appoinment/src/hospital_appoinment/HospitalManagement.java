package hospital_appoinment;

import java.time.LocalDateTime;
import java.util.Scanner;

public class HospitalManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AppointmentManager manager = new AppointmentManager();

        while (true) {
            System.out.println("\n===== Hospital Appointment System =====");
            System.out.println("1. Book Appointment");
            System.out.println("2. View All Appointments");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine(); // consume extra newline
                    System.out.print("Enter Patient Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Year (e.g., 2025): ");
                    int year = sc.nextInt();
                    System.out.print("Enter Month (1-12): ");
                    int month = sc.nextInt();
                    System.out.print("Enter Day: ");
                    int day = sc.nextInt();
                    System.out.print("Enter Hour (0-23): ");
                    int hour = sc.nextInt();
                    System.out.print("Enter Minutes (0-59): ");
                    int minute = sc.nextInt();

                    LocalDateTime time = LocalDateTime.of(year, month, day, hour, minute);
                    manager.addAppointment(name, time);
                    break;

                case 2:
                    manager.showAppointments();
                    break;

                case 3:
                    System.out.println("Thank you for using Hospital Management System!");
                    System.exit(0);

                default:
                    System.out.println("Invalid option! Try again.");
            }
        }
    }
}
