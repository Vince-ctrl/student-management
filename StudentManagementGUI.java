import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

/**
 * GUI-based Student Management Application
 */
public class StudentManagementGUI extends JFrame {
    private static final String FILE_NAME = "student.info";
    private List<Student> students = new ArrayList<>();

    private CardLayout cardLayout = new CardLayout();
    private JPanel mainPanel = new JPanel(cardLayout);

    public StudentManagementGUI() {
        setTitle("Student Management App");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        loadStudents();

        mainPanel.add(createMenuPanel(), "Menu");
        mainPanel.add(createDataInputPanel(), "Input");
        mainPanel.add(createEndUserPanel(), "View");

        add(mainPanel);
        cardLayout.show(mainPanel, "Menu");
        setVisible(true);
    }

    private JPanel createMenuPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 1, 10, 10));
        JButton inputBtn = new JButton("Data Input Mode");
        JButton viewBtn = new JButton("End User Mode");

        inputBtn.addActionListener(e -> cardLayout.show(mainPanel, "Input"));
        viewBtn.addActionListener(e -> cardLayout.show(mainPanel, "View"));

        panel.add(inputBtn);
        panel.add(viewBtn);
        return panel;
    }

    private JPanel createDataInputPanel() {
        JPanel panel = new JPanel(new GridLayout(15, 2, 5, 5));
        JTextField eduidField = new JTextField();
        JTextField studentIdField = new JTextField();
        JTextField birthdateField = new JTextField("yyyy-MM-dd");
        JTextField nameField = new JTextField();
        JTextField addressField = new JTextField();
        JTextField parentNamesField = new JTextField();
        JTextField parentPhoneField = new JTextField();
        JTextField parentEmailField = new JTextField();
        JTextField gradeField = new JTextField();
        JTextField genderField = new JTextField();
        JTextField accommodationsField = new JTextField();
        JTextField readingLevelField = new JTextField();

        JButton submitBtn = new JButton("Submit");
        JButton backBtn = new JButton("Back");

        submitBtn.addActionListener(e -> {
            try {
                String eduid = eduidField.getText().trim();
                if (!eduid.matches("\\d{9}")) throw new Exception("EDUID must be 9 digits.");

                LocalDate birthdate = LocalDate.parse(birthdateField.getText().trim());
                int age = Period.between(birthdate, LocalDate.now()).getYears();
                if (age < 5 || age > 21) throw new Exception("Age must be between 5 and 21.");

                Student student = new Student(
                        eduid,
                        studentIdField.getText().trim(),
                        birthdate,
                        nameField.getText().trim(),
                        addressField.getText().trim(),
                        parentNamesField.getText().trim(),
                        parentPhoneField.getText().trim(),
                        parentEmailField.getText().trim(),
                        Integer.parseInt(gradeField.getText().trim()),
                        genderField.getText().trim(),
                        accommodationsField.getText().trim(),
                        readingLevelField.getText().trim()
                );

                students.add(student);
                saveStudents();
                JOptionPane.showMessageDialog(this, "Student added successfully.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "Menu"));

        panel.add(new JLabel("EDUID:")); panel.add(eduidField);
        panel.add(new JLabel("Student ID:")); panel.add(studentIdField);
        panel.add(new JLabel("Birthdate:")); panel.add(birthdateField);
        panel.add(new JLabel("Name:")); panel.add(nameField);
        panel.add(new JLabel("Address:")); panel.add(addressField);
        panel.add(new JLabel("Parent Names:")); panel.add(parentNamesField);
        panel.add(new JLabel("Parent Phone:")); panel.add(parentPhoneField);
        panel.add(new JLabel("Parent Email:")); panel.add(parentEmailField);
        panel.add(new JLabel("Grade:")); panel.add(gradeField);
        panel.add(new JLabel("Gender:")); panel.add(genderField);
        panel.add(new JLabel("Accommodations:")); panel.add(accommodationsField);
        panel.add(new JLabel("Reading Level:")); panel.add(readingLevelField);
        panel.add(submitBtn); panel.add(backBtn);

        return panel;
    }

    private JPanel createEndUserPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        String[] columns = {
                "Name", "EDUID", "Student ID", "Age", "Birthdate", "Grade",
                "Gender", "Withdrawn", "Reading Level"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        for (Student s : students) {
            model.addRow(new Object[]{
                    s.getName(),
                    s.getEduid(),
                    s.getStudentId(),
                    s.getAge(),
                    s.getBirthdate(),
                    s.getGrade(),
                    s.getGender(),
                    s.isWithdrawn() ? "Yes" : "No",
                    s.getReadingLevel()
            });
        }

        JButton backBtn = new JButton("Back");
        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "Menu"));

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(backBtn, BorderLayout.SOUTH);
        return panel;
    }

    private void saveStudents() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(students);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Failed to save: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void loadStudents() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            Object obj = in.readObject();
            if (obj instanceof List<?>) {
                students = (List<Student>) obj;
            }
        } catch (IOException | ClassNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Failed to load: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(StudentManagementGUI::new);
    }
}