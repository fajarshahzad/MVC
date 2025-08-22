package View;

import Controller.StudentController;
import model.Student;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class MainView extends JFrame {
    private JTextField nameField, emailField, courseField, searchField;
    private JTable studentTable;
    private DefaultTableModel tableModel;
    private StudentController controller;

    public MainView() {
        controller = new StudentController();
        setTitle("🎓 Student Management System");
        setSize(850, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(245, 245, 245));

        // 🎨 Form Panel
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBorder(new EmptyBorder(15, 15, 10, 15));
        formPanel.setBackground(Color.WHITE);

        nameField = new JTextField();
        emailField = new JTextField();
        courseField = new JTextField();
        searchField = new JTextField();

        formPanel.add(new JLabel("👤 Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("📧 Email:"));
        formPanel.add(emailField);
        formPanel.add(new JLabel("📘 Course:"));
        formPanel.add(courseField);

        JButton addButton = createStyledButton("➕ Add");
        addButton.addActionListener(this::onAdd);
        JButton updateButton = createStyledButton("✏️ Update");
        updateButton.addActionListener(this::onUpdate);
        JButton deleteButton = createStyledButton("🗑️ Delete");
        deleteButton.addActionListener(this::onDelete);

        formPanel.add(addButton);
        formPanel.add(updateButton);
        formPanel.add(deleteButton);

        add(formPanel, BorderLayout.NORTH);

        // 🧾 Table Section
        tableModel = new DefaultTableModel(new Object[]{"ID", "Name", "Email", "Course"}, 0);
        studentTable = new JTable(tableModel);
        studentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        studentTable.setFont(new Font("Arial", Font.PLAIN, 14));
        studentTable.setRowHeight(24);
        studentTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 14));

        studentTable.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = studentTable.getSelectedRow();
                if (row != -1) {
                    nameField.setText(tableModel.getValueAt(row, 1).toString());
                    emailField.setText(tableModel.getValueAt(row, 2).toString());
                    courseField.setText(tableModel.getValueAt(row, 3).toString());
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(studentTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Student Records"));
        add(scrollPane, BorderLayout.CENTER);

        // 🔍 Search Panel
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setBorder(new EmptyBorder(10, 15, 10, 15));
        bottomPanel.setBackground(new Color(245, 245, 245));

        JLabel searchLabel = new JLabel("🔍 Search by name:");
        searchField.setFont(new Font("Arial", Font.PLAIN, 14));
        searchField.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                filterStudents();
            }
        });

        bottomPanel.add(searchLabel, BorderLayout.WEST);
        bottomPanel.add(searchField, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        loadStudents();
    }

    private void onAdd(ActionEvent e) {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String course = courseField.getText().trim();

        if (name.isEmpty() || email.isEmpty() || course.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.\\w+$")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid email address.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        controller.addStudent(name, email, course);
        clearForm();
        loadStudents();
        JOptionPane.showMessageDialog(this, "Student added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private void onUpdate(ActionEvent e) {
        int selected = studentTable.getSelectedRow();
        if (selected == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student to update.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) tableModel.getValueAt(selected, 0);
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String course = courseField.getText().trim();

        if (name.isEmpty() || email.isEmpty() || course.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields must be filled out.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Student updated = new Student(id, name, email, course);
        controller.updateStudent(updated);
        clearForm();
        loadStudents();
        JOptionPane.showMessageDialog(this, "Student updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private void onDelete(ActionEvent e) {
        int selected = studentTable.getSelectedRow();
        if (selected == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this student?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            int id = (int) tableModel.getValueAt(selected, 0);
            controller.deleteStudent(id);
            clearForm();
            loadStudents();
            JOptionPane.showMessageDialog(this, "Student deleted successfully!", "Deleted", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void filterStudents() {
        String keyword = searchField.getText().trim().toLowerCase();
        tableModel.setRowCount(0);
        List<Student> students = controller.getAllStudents();
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(keyword)) {
                tableModel.addRow(new Object[]{s.getId(), s.getName(), s.getEmail(), s.getCourse()});
            }
        }
    }

    private void loadStudents() {
        tableModel.setRowCount(0);
        List<Student> students = controller.getAllStudents();
        for (Student s : students) {
            tableModel.addRow(new Object[]{s.getId(), s.getName(), s.getEmail(), s.getCourse()});
        }
    }

    private void clearForm() {
        nameField.setText("");
        emailField.setText("");
        courseField.setText("");
        studentTable.clearSelection();
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setBackground(new Color(33, 150, 243));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBorder(BorderFactory.createLineBorder(new Color(30, 136, 229), 2));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }
}
