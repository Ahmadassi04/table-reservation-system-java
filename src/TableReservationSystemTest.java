package src;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TableReservationSystemTest {

    private ReservationManager reservationManager;
    private static final String TEST_CUSTOMER_NAME = "John Doe";
    private static final String TEST_DATE = "2024-01-01";
    private static final String TEST_TIME = "18:00";
    private static final String UPDATED_TEST_TIME = "19:00";

    @BeforeEach
    void setUp() {
        reservationManager = new ReservationManager();
        reservationManager.getReservations().clear(); // Clear all reservations before each test
    }

    @Test
    void testAddReservation() {
        Reservation reservation = new Reservation(TEST_CUSTOMER_NAME, TEST_DATE, TEST_TIME, 4);
        reservationManager.addReservation(reservation);

        List<Reservation> reservations = reservationManager.getReservations();
        assertEquals(1, reservations.size());
        assertEquals(TEST_CUSTOMER_NAME, reservations.get(0).getCustomerName());
    }

    @Test
    void testCancelReservation() {
        Reservation reservation = new Reservation(TEST_CUSTOMER_NAME, TEST_DATE, TEST_TIME, 4);
        reservationManager.addReservation(reservation);

        // Cancel the reservation
        reservationManager.cancelReservation(0);
        assertEquals(0, reservationManager.getReservations().size());
    }

    @Test
    void testUpdateReservation() {
        Reservation reservation = new Reservation(TEST_CUSTOMER_NAME, TEST_DATE, TEST_TIME, 4);
        reservationManager.addReservation(reservation);

        // Update the reservation
        Reservation updatedReservation = new Reservation(TEST_CUSTOMER_NAME, TEST_DATE, UPDATED_TEST_TIME, 2);
        reservationManager.updateReservation(0, updatedReservation);

        // Verify the update
        Reservation result = reservationManager.getReservations().get(0);
        assertEquals(UPDATED_TEST_TIME, result.getTime());
        assertEquals(2, result.getNumberOfPeople());
    }

    @Test
    void testIsAvailable() {
        Reservation reservation = new Reservation(TEST_CUSTOMER_NAME, TEST_DATE, TEST_TIME, 4);
        reservationManager.addReservation(reservation);

        // Check availability for the same date and time
        assertFalse(reservationManager.isAvailable(TEST_DATE, TEST_TIME));

        // Check availability for a different date and time
        assertTrue(reservationManager.isAvailable(TEST_DATE, UPDATED_TEST_TIME));
    }

    @Test
    void testFilterReservationsByDate() {
        Reservation reservation1 = new Reservation(TEST_CUSTOMER_NAME, TEST_DATE, TEST_TIME, 4);
        Reservation reservation2 = new Reservation(TEST_CUSTOMER_NAME, "2024-02-01", TEST_TIME, 2);
        reservationManager.addReservation(reservation1);
        reservationManager.addReservation(reservation2);

        // Filter by TEST_DATE
        List<Reservation> filtered = reservationManager.filterReservationsByDate(TEST_DATE);
        assertEquals(1, filtered.size());
        assertEquals(TEST_CUSTOMER_NAME, filtered.get(0).getCustomerName());
    }

    @Test
    void testSaveAndLoadReservations() {
        Reservation reservation = new Reservation(TEST_CUSTOMER_NAME, TEST_DATE, TEST_TIME, 4);
        reservationManager.addReservation(reservation);

        // Save reservations to a file
        String testFileName = "test_reservations.dat";
        reservationManager.saveReservations(testFileName);

        // Clear the current reservations
        reservationManager.getReservations().clear();
        assertEquals(0, reservationManager.getReservations().size());

        // Load reservations from the file
        reservationManager.loadReservations(testFileName);
        assertEquals(1, reservationManager.getReservations().size());
        assertEquals(TEST_CUSTOMER_NAME, reservationManager.getReservations().get(0).getCustomerName());

        // Cleanup the test file
        File file = new File(testFileName);
        assertTrue(file.delete());
    }
}
