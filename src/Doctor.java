import java.util.*;

class Doctor {
    String name;
    String specialty;
    List<Patient> patients; // Association

    Doctor(String name, String specialty) {
        this.name = name;
        this.specialty = specialty;
        this.patients = new ArrayList<>();
    }

    void treat(Patient p) {
        patients.add(p);
        System.out.println(name + " is treating " + p.name);
    }
}