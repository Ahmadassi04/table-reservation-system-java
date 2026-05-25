package src;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;


public class TableReservationSystem extends JFrame {
    private ReservationManager reservationManager = new ReservationManager();
    private DefaultTableModel tableModel;

    public TableReservationSystem() {
        setTitle("Table Reservation System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Set the background color of the main frame
        getContentPane().setBackground(Color.LIGHT_GRAY);
        
        // Load reservations from file on startup
        reservationManager.loadReservations();

        // Table setup
        tableModel = new DefaultTableModel(new String[]{"Customer", "Date", "Time", "People"}, 0);
        JTable reservationTable = new JTable(tableModel);
        reservationTable.setBackground(Color.WHITE);
        reservationTable.setSelectionBackground(Color.BLUE);
        reservationTable.setSelectionForeground(Color.green);
        JScrollPane scrollPane = new JScrollPane(reservationTable);
        add(scrollPane, BorderLayout.CENTER);

        // Display loaded reservations in the table
        for (Reservation reservation : reservationManager.getReservations()) {
            tableModel.addRow(new Object[]{
                reservation.getCustomerName(),
                reservation.getDate(),
                reservation.getTime(),
                reservation.getNumberOfPeople()
            });
        }

        // Input fields panel
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        inputPanel.setBackground(new Color(0x9370DB));
        JLabel nameLabel = new JLabel("Customer Name:");
        JTextField nameField = new JTextField();
        JLabel dateLabel = new JLabel("Date (YYYY-MM-DD):");
        JTextField dateField = new JTextField();
        JLabel timeLabel = new JLabel("Time (HH:MM):");
        JTextField timeField = new JTextField();
        JLabel peopleLabel = new JLabel("Number of People:");
        JTextField peopleField = new JTextField();

        inputPanel.add(nameLabel);
        inputPanel.add(nameField);
        inputPanel.add(dateLabel);
        inputPanel.add(dateField);
        inputPanel.add(timeLabel);
        inputPanel.add(timeField);
        inputPanel.add(peopleLabel);
        inputPanel.add(peopleField);

        // Filter panel
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        filterPanel.setBackground(new Color(0x33a9cd));
        JLabel filterDateLabel = new JLabel("Filter by Date (YYYY-MM-DD):");
        JTextField filterDateField = new JTextField(10);
        JButton applyFilterButton = new JButton("Apply Filter");
        JButton resetFilterButton = new JButton("Reset Filter");

        filterPanel.add(filterDateLabel);
        filterPanel.add(filterDateField);
        filterPanel.add(applyFilterButton);
        filterPanel.add(resetFilterButton);

        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(new Color(0x33a9cd));
        JButton addButton = new JButton("Add Reservation");
        JButton cancelButton = new JButton("Cancel Reservation");
        JButton updateButton = new JButton("Update Reservation");

        buttonPanel.add(addButton);
        buttonPanel.add(cancelButton);
        buttonPanel.add(updateButton);

        addButton.addActionListener(e -> {
            String name = nameField.getText();
            String date = dateField.getText();
            String time = timeField.getText();
            int people = Integer.parseInt(peopleField.getText());

            // Check availability before adding the reservation
            if (!reservationManager.isAvailable(date, time)) {
                JOptionPane.showMessageDialog(null, "Table is not available at this date and time. Please choose another slot.");
                return; // Exit if table is not available
            }

            // Add reservation to the manager and table
            Reservation reservation = new Reservation(name, date, time, people);
            reservationManager.addReservation(reservation);

            tableModel.addRow(new Object[]{name, date, time, people});

            // Clear the input fields after adding
            nameField.setText("");
            dateField.setText("");
            timeField.setText("");
            peopleField.setText("");
        });

        cancelButton.addActionListener(e -> {
            int selectedRow = reservationTable.getSelectedRow();
            if (selectedRow != -1) {
                reservationManager.cancelReservation(selectedRow);
                tableModel.removeRow(selectedRow);
            } else {
                JOptionPane.showMessageDialog(null, "Please select a reservation to cancel.");
            }
        });

        updateButton.addActionListener(e -> {
            int selectedRow = reservationTable.getSelectedRow();
            if (selectedRow != -1) {
                String updatedName = nameField.getText();
                String updatedDate = dateField.getText();
                String updatedTime = timeField.getText();
                int updatedPeople = Integer.parseInt(peopleField.getText());

                Reservation updatedReservation = new Reservation(updatedName, updatedDate, updatedTime, updatedPeople);
                reservationManager.updateReservation(selectedRow, updatedReservation);

                // Update the table with the new values
                tableModel.setValueAt(updatedName, selectedRow, 0);
                tableModel.setValueAt(updatedDate, selectedRow, 1);
                tableModel.setValueAt(updatedTime, selectedRow, 2);
                tableModel.setValueAt(updatedPeople, selectedRow, 3);

                // Clear the input fields after updating
                nameField.setText("");
                dateField.setText("");
                timeField.setText("");
                peopleField.setText("");
            } else {
                JOptionPane.showMessageDialog(null, "Please select a reservation to update.");
            }
        });

        applyFilterButton.addActionListener(e -> {
            String filterDate = filterDateField.getText();
            tableModel.setRowCount(0); // Clear the table before adding filtered rows
            for (Reservation reservation : reservationManager.filterReservationsByDate(filterDate)) {
                tableModel.addRow(new Object[]{
                    reservation.getCustomerName(),
                    reservation.getDate(),
                    reservation.getTime(),
                    reservation.getNumberOfPeople()
                });
            }
        });

        resetFilterButton.addActionListener(e -> {
            tableModel.setRowCount(0); // Clear the table
            for (Reservation reservation : reservationManager.getReservations()) {
                tableModel.addRow(new Object[]{
                    reservation.getCustomerName(),
                    reservation.getDate(),
                    reservation.getTime(),
                    reservation.getNumberOfPeople()
                });
            }
        });

        // Add components to the main layout
        JPanel northPanel = new JPanel();
        northPanel.setLayout(new BorderLayout());
        northPanel.add(inputPanel, BorderLayout.NORTH);
        northPanel.add(filterPanel, BorderLayout.SOUTH);
        add(northPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.SOUTH);

        // Add a menu bar with Save and Load options
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("Reservations Inputs");
        JMenuItem saveItem = new JMenuItem("Save Reservations");
        JMenuItem loadItem = new JMenuItem("Load Reservations");

        saveItem.addActionListener(e -> reservationManager.saveReservations());
        loadItem.addActionListener(e -> {
            reservationManager.loadReservations();
            resetFilterButton.doClick(); // Refresh the table
        });

        fileMenu.add(saveItem);
        fileMenu.add(loadItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TableReservationSystem system = new TableReservationSystem();
            system.setVisible(true);
        });
    }
}
