import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        Clinic clinic = new Clinic("CEMTRO Clinic");
        Doctor doctor = new Doctor("Dr. Lopez", "Orthopedics");
        Patient patient = new Patient("Tomás", 23);

        clinic.addDoctor(doctor);
        doctor.treat(patient);

        Appointment appointment = new Appointment();
        appointment.schedule(doctor, patient, LocalDateTime.now().plusDays(1));
    }
}
