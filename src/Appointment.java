import java.time.LocalDateTime;

class Appointment {
    void schedule(Doctor d, Patient p, LocalDateTime date) {
        System.out.println("Appointment scheduled for: " + date);
        System.out.println("Doctor: " + d.name + " | Patient: " + p.name);
    }
}