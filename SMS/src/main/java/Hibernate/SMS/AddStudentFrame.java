package Hibernate.SMS;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JOptionPane;

public class AddStudentFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField nameField;
    private JTextField cgpaField;
    private JTextField genderField;
    private JTextField emailField;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    AddStudentFrame frame = new AddStudentFrame();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public AddStudentFrame() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 450, 350);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblNewLabel = new JLabel("Add Student");
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblNewLabel.setBounds(160, 11, 120, 20);
        contentPane.add(lblNewLabel);

        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(50, 60, 80, 20);
        contentPane.add(lblName);

        nameField = new JTextField();
        nameField.setBounds(140, 60, 200, 20);
        contentPane.add(nameField);

        JLabel lblCgpa = new JLabel("CGPA:");
        lblCgpa.setBounds(50, 95, 80, 20);
        contentPane.add(lblCgpa);

        cgpaField = new JTextField();
        cgpaField.setBounds(140, 95, 200, 20);
        contentPane.add(cgpaField);

        JLabel lblGender = new JLabel("Gender:");
        lblGender.setBounds(50, 130, 80, 20);
        contentPane.add(lblGender);

        genderField = new JTextField();
        genderField.setBounds(140, 130, 200, 20);
        contentPane.add(genderField);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(50, 165, 80, 20);
        contentPane.add(lblEmail);

        emailField = new JTextField();
        emailField.setBounds(140, 165, 200, 20);
        contentPane.add(emailField);

        JButton btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(160, 210, 100, 30);
        contentPane.add(btnSubmit);

        btnSubmit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText().trim();
                String cgpaText = cgpaField.getText().trim();
                String gender = genderField.getText().trim();
                String email = emailField.getText().trim();

                if (name.isEmpty() || cgpaText.isEmpty() || gender.isEmpty() || email.isEmpty()) {
                    JOptionPane.showMessageDialog(AddStudentFrame.this, "Please fill all fields", "Validation", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int cgpa;
                try {
                    cgpa = Integer.parseInt(cgpaText);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(AddStudentFrame.this, "CGPA must be a number", "Validation", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                Student s = new Student(name, cgpa, gender, email);
                int id = StudentDAO.addStudent(s);
                if (id > 0) {
                    JOptionPane.showMessageDialog(AddStudentFrame.this, "Student added with id: " + id);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(AddStudentFrame.this, "Failed to add student", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}
