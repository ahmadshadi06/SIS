import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/* ======================
   Super Class
====================== */
class Person {
    protected int id;
    protected String name;

    public Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/* ======================
   Sub Class (Student)
====================== */
class Student extends Person {
    private String major;

    public Student(int id, String name, String major) {
        super(id, name);
        this.major = major;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }
}

/* ======================
   Main GUI Class
====================== */
public class SIS_StudentProfile extends JFrame {

    JTextField txtId, txtName, txtMajor;
    JTextArea output;

    JButton btnSearch, btnAdd, btnUpdate, btnDelete;

    ArrayList<Student> students = new ArrayList<>();

    public SIS_StudentProfile() {

        // Sample data
        students.add(new Student(101, "Ahmad", "IT"));
        students.add(new Student(103, "hussein", "software eng"));
        students.add(new Student(105, "Omar", "Business"));

        setTitle("Student Profile System - SIS");
        setSize(500, 420);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(new JLabel("Enter Student ID:"));
        txtId = new JTextField(10);
        add(txtId);

        add(new JLabel("Enter Name:"));
        txtName = new JTextField(10);
        add(txtName);

        add(new JLabel("Enter Major:"));
        txtMajor = new JTextField(10);
        add(txtMajor);

        btnSearch = new JButton("Search");
        btnAdd = new JButton("Add Student");
        btnUpdate = new JButton("Update Student");
        btnDelete = new JButton("Delete Student");

        add(btnSearch);
        add(btnAdd);
        add(btnUpdate);
        add(btnDelete);

        output = new JTextArea(12, 40);
        output.setEditable(false);
        add(output);

        /* ======================
           Event Handling
        ======================= */

        btnSearch.addActionListener(e -> {
            Integer id = getIdFromField();
            if (id == null) return;

            Student s = binarySearch(id);

            if (s != null) {
                JOptionPane.showMessageDialog(this,
                        "Student Found:\nID: " + s.getId() +
                                "\nName: " + s.getName() +
                                "\nMajor: " + s.getMajor());
            } else {
                JOptionPane.showMessageDialog(this, "Student not found.");
            }
        });

        btnAdd.addActionListener(e -> {
            Integer id = getIdFromField();
            if (id == null) return;

            String name = txtName.getText().trim();
            String major = txtMajor.getText().trim();

            if (name.isEmpty() || major.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }

            if (binarySearch(id) != null) {
                JOptionPane.showMessageDialog(this, "Student already exists.");
                return;
            }

            students.add(new Student(id, name, major));
            JOptionPane.showMessageDialog(this, "Student added successfully.");
            displayAllStudents();
        });

        btnUpdate.addActionListener(e -> {
            Integer id = getIdFromField();
            if (id == null) return;

            String name = txtName.getText().trim();
            String major = txtMajor.getText().trim();

            Student s = binarySearch(id);

            if (s != null) {
                if (!name.isEmpty()) s.setName(name);
                if (!major.isEmpty()) s.setMajor(major);

                JOptionPane.showMessageDialog(this, "Student updated successfully.");
                displayAllStudents();
            } else {
                JOptionPane.showMessageDialog(this, "Student not found.");
            }
        });

        btnDelete.addActionListener(e -> {
            Integer id = getIdFromField();
            if (id == null) return;

            Student s = binarySearch(id);

            if (s != null) {
                students.remove(s);
                JOptionPane.showMessageDialog(this, "Student deleted successfully.");
                displayAllStudents();
            } else {
                JOptionPane.showMessageDialog(this, "Student not found.");
            }
        });

        displayAllStudents();
        setVisible(true);
    }

    /* ======================
       Binary Search
    ======================= */
    private Student binarySearch(int id) {
        students.sort((a, b) -> Integer.compare(a.getId(), b.getId()));

        int low = 0;
        int high = students.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int midId = students.get(mid).getId();

            if (midId == id)
                return students.get(mid);
            else if (midId < id)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return null;
    }

    private void displayAllStudents() {
        output.setText("Student List:\n");
        for (Student s : students) {
            output.append("ID: " + s.getId() +
                    ", Name: " + s.getName() +
                    ", Major: " + s.getMajor() + "\n");
        }
    }

    private Integer getIdFromField() {
        String text = txtId.getText().trim();

        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Student ID.");
            return null;
        }

        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID must be numeric.");
            return null;
        }
    }

    public static void main(String[] args) {
        new SIS_StudentProfile();
    }
}