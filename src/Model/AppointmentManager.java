package Model;

import java.io.*;
import java.time.LocalDate;
import java.util.*;


public class AppointmentManager {

        private static AppointmentManager instance;
        private final Map<String, Appointment> appointments;
        private final List<Observer> observers;
    // Representation Invariant (RI):
    // appointments != null
    // observers != null
    // no null keys or null values in appointments
    // for every entry (key, value) in appointments: key.equals(value.getId()) == true

    // Abstraction Function (AF):
    // AF(appointments, observers) =
    //   maps each unique appointment ID to its corresponding Appointment object,
    //   representing the stored calendar schedule and the list of observers
    //   that react to state changes.

        private AppointmentManager() {
            this.appointments = new HashMap<>();
            this.observers = new ArrayList<>();
        }

        public static synchronized AppointmentManager getInstance() {
            if (instance == null) instance = new AppointmentManager();
            return instance;
        }

        private boolean checkRep() {
            if (appointments == null) return false;
            for (Map.Entry<String, Appointment> entry : appointments.entrySet()) {
                if (entry.getKey() == null || entry.getValue() == null) return false;
                if (!entry.getKey().equals(entry.getValue().getId())) return false;
            }
            return true;
        }

        // ---------------- Methods Specification ----------------
        public void addAppointment(Appointment a) {
            if (!checkRep()) throw new IllegalStateException("RI violation before add.");
            if (a == null) throw new IllegalArgumentException("Cannot add null appointment.");
            if (appointments.containsKey(a.getId()))
                throw new IllegalStateException("Appointment with this ID already exists.");
            appointments.put(a.getId(), a);
            if (!checkRep()) throw new IllegalStateException("RI violation after add.");
            notifyAllObservers();
        }

        public void deleteAppointment(String id) {
            if (!checkRep()) throw new IllegalStateException("RI violation before delete.");
            if (!appointments.containsKey(id)) throw new NoSuchElementException("ID not found.");
            appointments.remove(id);
            notifyAllObservers();
        }

        public List<Appointment> findAppointmentsByKeyword(String keywordRegex) {
            List<Appointment> found = new ArrayList<>();
            for (Appointment a : appointments.values()) {
                if (a.getTitle().matches(keywordRegex) ||
                        (a.getNote() != null && a.getNote().matches(keywordRegex))) {
                    found.add(a);
                }
            }
            return found;
        }

        public List<Appointment> findAppointmentsByDate(LocalDate date) {
            List<Appointment> results = new ArrayList<>();
            for (Appointment a : appointments.values()) {
                if (a.getDate().equals(date)) results.add(a);
            }
            return results;
        }

        public List<Appointment> getAllAppointments() {
            return new ArrayList<>(appointments.values());
        }

        public void registerObserver(Observer o) {
            if (o != null && !observers.contains(o)) observers.add(o);
        }

        public void notifyAllObservers() {
            for (Observer o : observers) o.update();
        }

        public void saveAppointmentsToFile() throws IOException {
            try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("appointments.dat"))) {
                out.writeObject(new ArrayList<>(appointments.values()));
            }
        }

        public void loadAppointmentsFromFile() throws IOException, ClassNotFoundException {
            try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("appointments.dat"))) {
                List<Appointment> list = (List<Appointment>) in.readObject();
                for (Appointment a : list) addAppointment(a);
            }
        }
    }



