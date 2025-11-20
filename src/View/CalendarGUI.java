package View;

import Controller.CalendarController;
import Model.Appointment;
import Model.AppointmentManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class CalendarGUI {

    private CalendarController controller = new CalendarController();
    private DefaultTableModel tableModel;

    public CalendarGUI() {
        JFrame frame = new JFrame("Calendar App");
        frame.setSize(800, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Table to show appointments
        tableModel = new DefaultTableModel(new String[]{"ID","Title","Date","Time","Note","Important","Complete"}, 0);
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        // Input panel
        JPanel inputPanel = new JPanel(new GridLayout(6, 2));
        JTextField idField = new JTextField();
        JTextField titleField = new JTextField();
        JTextField dateField = new JTextField();
        JTextField timeField = new JTextField();
        JTextField noteField = new JTextField();
        JCheckBox importantCheck = new JCheckBox();

        inputPanel.add(new JLabel("ID:")); inputPanel.add(idField);
        inputPanel.add(new JLabel("Title:")); inputPanel.add(titleField);
        inputPanel.add(new JLabel("Date (YYYY-MM-DD):")); inputPanel.add(dateField);
        inputPanel.add(new JLabel("Time (HH:MM):")); inputPanel.add(timeField);
        inputPanel.add(new JLabel("Note:")); inputPanel.add(noteField);
        inputPanel.add(new JLabel("Important:")); inputPanel.add(importantCheck);

        // Buttons panel
        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton searchKeywordButton = new JButton("Search Keyword");
        JButton searchDateButton = new JButton("Search Date");

        buttonPanel.add(addButton); buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton); buttonPanel.add(searchKeywordButton); buttonPanel.add(searchDateButton);

        // Frame layout
        frame.setLayout(new BorderLayout());
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        // Show frame
        frame.setVisible(true);

        // --- Button Actions ---
        addButton.addActionListener(e -> {
            try {
                controller.createNewAppointment(
                        idField.getText(),
                        titleField.getText(),
                        dateField.getText(),
                        timeField.getText(),
                        noteField.getText()
                );
                refreshTable();
                JOptionPane.showMessageDialog(frame,"Appointment Added!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame,"Error: "+ex.getMessage());
            }
        });

        deleteButton.addActionListener(e -> {
            try {
                controller.deleteAppointment(idField.getText());
                refreshTable();
                JOptionPane.showMessageDialog(frame,"Appointment Deleted!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame,"Error: "+ex.getMessage());
            }
        });

        updateButton.addActionListener(e -> {
            try {
                Appointment updated = new Appointment(
                        idField.getText(),
                        titleField.getText(),
                        LocalDate.parse(dateField.getText()),
                        LocalTime.parse(timeField.getText()),
                        noteField.getText(),
                        importantCheck.isSelected(),
                        false
                );
                controller.updateAppointment(updated);
                refreshTable();
                JOptionPane.showMessageDialog(frame,"Appointment Updated!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame,"Error: "+ex.getMessage());
            }
        });

        searchKeywordButton.addActionListener(e -> {
            String keyword = JOptionPane.showInputDialog(frame,"Enter keyword:");
            if (keyword != null) {
                List<Appointment> results = AppointmentManager.getInstance().findAppointmentsByKeyword(keyword);
                refreshTable(results);
            }
        });

        searchDateButton.addActionListener(e -> {
            String dateStr = JOptionPane.showInputDialog(frame,"Enter date (YYYY-MM-DD):");
            if (dateStr != null) {
                LocalDate date = LocalDate.parse(dateStr);
                List<Appointment> results = AppointmentManager.getInstance().findAppointmentsByDate(date);
                refreshTable(results);
            }
        });

        // Initial load
        refreshTable();
    }

    private void refreshTable() {
        refreshTable(AppointmentManager.getInstance().getAllAppointments());
    }

    private void refreshTable(List<Appointment> appointments) {
        tableModel.setRowCount(0);
        for (Appointment a : appointments) {
            tableModel.addRow(new Object[]{
                    a.getId(),
                    a.getTitle(),
                    a.getDate(),
                    a.getTime(),
                    a.getNote(),
                    a.isImportant(),
                    a.isComplete()
            });
        }
    }


}
