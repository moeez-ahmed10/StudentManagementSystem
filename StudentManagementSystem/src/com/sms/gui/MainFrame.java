package com.sms.gui;

import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import com.sms.exception.InvalidStudentException;
import com.sms.model.Student;
import com.sms.service.StudentService;

public class MainFrame extends JFrame {

    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtEmail;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnSearch;

    private JTable table;
    private DefaultTableModel tableModel;

    private StudentService service;

    public MainFrame() {

        service = new StudentService();

        setTitle("Student Management System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new FlowLayout());

        // Labels
        JLabel lblId = new JLabel("ID:");
        JLabel lblName = new JLabel("Name:");
        JLabel lblEmail = new JLabel("Email:");

        // Text Fields
        txtId = new JTextField(15);
        txtName = new JTextField(15);
        txtEmail = new JTextField(15);

        // Buttons
        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnSearch = new JButton("Search");

        // Table
        String[] columns = {"ID", "Name", "Email"};

        tableModel = new DefaultTableModel(columns, 0);

        table = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.setPreferredSize(
                new java.awt.Dimension(650, 250));

        // Add Components
        add(lblId);
        add(txtId);

        add(lblName);
        add(txtName);

        add(lblEmail);
        add(txtEmail);

        add(btnAdd);
        add(btnUpdate);
        add(btnDelete);
        add(btnSearch);

        add(scrollPane);

        // ADD BUTTON
        btnAdd.addActionListener(e -> {

            try {

                int id =
                        Integer.parseInt(txtId.getText());

                String name =
                        txtName.getText();

                String email =
                        txtEmail.getText();

                Student student =
                        new Student(id, name, email);

                service.addStudent(student);

                refreshTable();

                JOptionPane.showMessageDialog(
                        null,
                        "Student Added Successfully!");

            }

            catch (InvalidStudentException ex) {

                JOptionPane.showMessageDialog(
                        null,
                        ex.getMessage());

            }

            catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "ID must be a number.");

            }

            catch (NullPointerException ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Required data is missing.");

            }

        });

        // SEARCH BUTTON
        btnSearch.addActionListener(e -> {

            try {

                int id =
                        Integer.parseInt(txtId.getText());

                Student student =
                        service.searchStudent(id);

                if (student != null) {

                    txtName.setText(
                            student.getName());

                    txtEmail.setText(
                            student.getEmail());

                    JOptionPane.showMessageDialog(
                            null,
                            "Student Found!");

                }

                else {

                    JOptionPane.showMessageDialog(
                            null,
                            "Student Not Found!");

                }

            }

            catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Enter a valid ID.");

            }

            catch (NullPointerException ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Required data is missing.");

            }

        });

        // DELETE BUTTON
        btnDelete.addActionListener(e -> {

            try {

                int id =
                        Integer.parseInt(txtId.getText());

                boolean deleted =
                        service.deleteStudent(id);

                if (deleted) {

                    refreshTable();

                    JOptionPane.showMessageDialog(
                            null,
                            "Student Deleted!");

                }

                else {

                    JOptionPane.showMessageDialog(
                            null,
                            "Student Not Found!");

                }

            }

            catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Enter a valid ID.");

            }

            catch (NullPointerException ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Required data is missing.");

            }

        });

        // UPDATE BUTTON
        btnUpdate.addActionListener(e -> {

            try {

                int id =
                        Integer.parseInt(txtId.getText());

                String name =
                        txtName.getText();

                String email =
                        txtEmail.getText();

                boolean updated =
                        service.updateStudent(
                                id,
                                name,
                                email);

                if (updated) {

                    refreshTable();

                    JOptionPane.showMessageDialog(
                            null,
                            "Student Updated!");

                }

                else {

                    JOptionPane.showMessageDialog(
                            null,
                            "Student Not Found!");

                }

            }

            catch (InvalidStudentException ex) {

                JOptionPane.showMessageDialog(
                        null,
                        ex.getMessage());

            }

            catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "ID must be a number.");

            }

            catch (NullPointerException ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Required data is missing.");

            }

        });

        refreshTable();
    }

    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Student student :
                service.getAllStudents()) {

            Object[] row = {

                    student.getId(),
                    student.getName(),
                    student.getEmail()

            };

            tableModel.addRow(row);
        }
    }

    public static void main(String[] args) {

        MainFrame frame =
                new MainFrame();

        frame.setVisible(true);
    }
}