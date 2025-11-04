import java.util.*;

class Clinic {
    String name;
    List<Doctor> doctors;      // Aggregation
    List<Room> rooms;          // Composition

    Clinic(String name) {
        this.name = name;
        this.doctors = new ArrayList<>();
        this.rooms = new ArrayList<>();

        // Composition: the clinic creates its own rooms
        rooms.add(new Room(101));
        rooms.add(new Room(102));
    }

    void addDoctor(Doctor d) {
        doctors.add(d);
    }
}