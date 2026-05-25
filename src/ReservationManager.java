package src;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ReservationManager {
    private List<Reservation> reservations = new ArrayList<>();
    private static final String DEFAULT_FILE_NAME = "reservations.dat";

    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
        saveReservations(); // Save after adding
    }

    public void cancelReservation(int index) {
        if (index >= 0 && index < reservations.size()) {
            reservations.remove(index);
            saveReservations(); // Save after canceling
        } else {
            throw new IndexOutOfBoundsException("Invalid index");
        }
    }

    public void updateReservation(int index, Reservation updatedReservation) {
        if (index >= 0 && index < reservations.size()) {
            reservations.set(index, updatedReservation);
            saveReservations(); // Save after updating
        } else {
            throw new IndexOutOfBoundsException("Invalid index");
        }
    }

    public List<Reservation> filterReservationsByDate(String date) {
        List<Reservation> filteredReservations = new ArrayList<>();
        for (Reservation reservation : reservations) {
            if (reservation.getDate().equals(date)) {
                filteredReservations.add(reservation);
            }
        }
        return filteredReservations;
    }

    public boolean isAvailable(String date, String time) {
        for (Reservation reservation : reservations) {
            if (reservation.getDate().equals(date) && reservation.getTime().equals(time)) {
                return false;
            }
        }
        return true;
    }

    public void saveReservations() {
        saveReservations(DEFAULT_FILE_NAME);
    }

    public void saveReservations(String fileName) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(reservations);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadReservations() {
        loadReservations(DEFAULT_FILE_NAME);
    }

    public void loadReservations(String fileName) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            reservations = (List<Reservation>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("No saved reservations found or failed to load.");
        }
    }

    public List<Reservation> getReservations() {
        return reservations;
    }
}
