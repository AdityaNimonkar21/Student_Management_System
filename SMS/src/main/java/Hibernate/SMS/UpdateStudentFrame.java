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

public class UpdateStudentFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField idField;
	private JTextField nameField;
	private JTextField cgpaField;
	private JTextField genderField;
	private JTextField emailField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					UpdateStudentFrame frame = new UpdateStudentFrame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public UpdateStudentFrame() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 531, 370);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Update Student Detail");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel.setBounds(158, 23, 186, 41);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Student Id:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 12));
		lblNewLabel_1.setBounds(61, 82, 119, 14);
		contentPane.add(lblNewLabel_1);
		
		idField = new JTextField();
		idField.setBounds(168, 80, 119, 20);
		contentPane.add(idField);
		idField.setColumns(10);
		
		JLabel lblName = new JLabel("Name:");
		lblName.setBounds(61, 115, 80, 14);
		contentPane.add(lblName);
		nameField = new JTextField();
		nameField.setBounds(168, 112, 200, 20);
		contentPane.add(nameField);
		
		JLabel lblCgpa = new JLabel("CGPA:");
		lblCgpa.setBounds(61, 145, 80, 14);
		contentPane.add(lblCgpa);
		cgpaField = new JTextField();
		cgpaField.setBounds(168, 142, 200, 20);
		contentPane.add(cgpaField);
		
		JLabel lblGender = new JLabel("Gender:");
		lblGender.setBounds(61, 175, 80, 14);
		contentPane.add(lblGender);
		genderField = new JTextField();
		genderField.setBounds(168, 172, 200, 20);
		contentPane.add(genderField);
		
		JLabel lblEmail = new JLabel("Email:");
		lblEmail.setBounds(61, 205, 80, 14);
		contentPane.add(lblEmail);
		emailField = new JTextField();
		emailField.setBounds(168, 202, 200, 20);
		contentPane.add(emailField);
		
		JButton btnNewButton = new JButton("Submit");
		btnNewButton.setBounds(198, 239, 89, 23);
		contentPane.add(btnNewButton);

		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String idText = idField.getText().trim();
				if (idText.isEmpty()) {
					JOptionPane.showMessageDialog(UpdateStudentFrame.this, "Enter id", "Validation", JOptionPane.WARNING_MESSAGE);
					return;
				}
				int id;
				try {
					id = Integer.parseInt(idText);
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(UpdateStudentFrame.this, "Id must be a number", "Validation", JOptionPane.WARNING_MESSAGE);
					return;
				}
				String name = nameField.getText().trim();
				String cgpaText = cgpaField.getText().trim();
				String gender = genderField.getText().trim();
				String email = emailField.getText().trim();
				if (name.isEmpty() || cgpaText.isEmpty() || gender.isEmpty() || email.isEmpty()) {
					JOptionPane.showMessageDialog(UpdateStudentFrame.this, "Please fill all fields", "Validation", JOptionPane.WARNING_MESSAGE);
					return;
				}
				int cgpa;
				try {
					cgpa = Integer.parseInt(cgpaText);
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(UpdateStudentFrame.this, "CGPA must be a number", "Validation", JOptionPane.WARNING_MESSAGE);
					return;
				}
				Student s = new Student(id, name, cgpa, gender, email);
				boolean ok = StudentDAO.updateStudent(s);
				if (ok) {
					JOptionPane.showMessageDialog(UpdateStudentFrame.this, "Updated student with id: " + id);
					dispose();
				} else {
					JOptionPane.showMessageDialog(UpdateStudentFrame.this, "Student not found or update failed", "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});

	}

}