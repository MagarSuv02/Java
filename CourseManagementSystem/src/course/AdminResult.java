package course;

import java.awt.EventQueue;
import java.awt.Image;

import javax.swing.ImageIcon;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JTable;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.event.ActionEvent;
import javax.swing.table.DefaultTableModel;

import java.sql.Statement;

import javax.swing.JScrollPane;

public class AdminResult extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AdminResult frame = new AdminResult();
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
	public AdminResult() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 966, 645);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 204, 204));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(230, 230, 250));
		panel.setBounds(0, 0, 198, 606);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblAdmin = new JLabel("Welcome Admin");
		lblAdmin.setBounds(36, 62, 135, 41);
		panel.add(lblAdmin);
		lblAdmin.setFont(new Font("Tahoma", Font.BOLD, 15));
		
		JButton btnNewButton = new JButton("Dashboard");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AdminDashboard dash = new AdminDashboard();
				dash.setVisible(true);
				dispose();
			}
		});
		btnNewButton.setBounds(42, 109, 120, 41);
		panel.add(btnNewButton);
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 15));
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setBounds(64, 11, 60, 63);
		panel.add(lblNewLabel);
		Image img= new ImageIcon(this.getClass().getResource("/AdminPic.png")).getImage();
		lblNewLabel.setIcon(new ImageIcon(img));
		
		JButton btnCourses = new JButton("Courses");
		btnCourses.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AdminCourse c = new AdminCourse();
				c.setVisible(true);
				dispose();
			}
		});
		btnCourses.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnCourses.setBounds(42, 195, 113, 41);
		panel.add(btnCourses);
		
		JButton btnTeachers = new JButton("Teachers");
		btnTeachers.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AdminTeacher adteach = new AdminTeacher();
				adteach.setVisible(true);
				dispose();
			}
		});
		btnTeachers.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnTeachers.setBounds(42, 285, 113, 41);
		panel.add(btnTeachers);
		
		JButton btnStudent = new JButton("Logout");
		btnStudent.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				MainPage main = new MainPage();
        		main.setVisible(true);
        		dispose();
			}
		});
		btnStudent.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnStudent.setBounds(42, 489, 113, 41);
		panel.add(btnStudent);
		
		JButton btnResult = new JButton("Result");
		btnResult.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnResult.setBounds(36, 397, 113, 41);
		panel.add(btnResult);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(234, 119, 674, 263);
		contentPane.add(scrollPane);
		
		table = new JTable();
        scrollPane.setViewportView(table);
        table.setModel(new DefaultTableModel(
                new Object[][]{},
                new String[]{"StudentID", "StudentName", "Marks", "Result"} // Add a column for result
        ));

        JLabel lblNewLabel_1 = new JLabel("Result Slip for students");
        lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 19));
        lblNewLabel_1.setBounds(470, 60, 240, 49);
        contentPane.add(lblNewLabel_1);
        
        JButton btnNewButton_1 = new JButton("Assign the result to the students");
        btnNewButton_1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                DefaultTableModel model = (DefaultTableModel) table.getModel();
                for (int i = 0; i < model.getRowCount(); i++) {
                    int marks = (int) model.getValueAt(i, 2); // Get marks from the table
                    String studentName = (String) model.getValueAt(i, 1); // Get student name from the table
                    String result = (String) model.getValueAt(i, 3); // Get result from the table

                    // Display a message dialog based on the result
                    if (result.equals("Pass")) {
                        JOptionPane.showMessageDialog(contentPane, studentName + "has passed", "Pass", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(contentPane, studentName + "has failed", "Fail", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        btnNewButton_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
        btnNewButton_1.setBounds(418, 419, 316, 49);
        contentPane.add(btnNewButton_1);

        // Fetch data from smarks table
        fetchAndDisplayResult();
	}
	private void fetchAndDisplayResult() {
		DefaultTableModel model = (DefaultTableModel) table.getModel();
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/suvfinal", "root", "");
            Statement stmt = con.createStatement();
            // Execute query to retrieve data
            ResultSet rs = stmt.executeQuery("SELECT * FROM smarks");
            // Process the result set
            while (rs.next()) {
                int studentID = rs.getInt("StudentID");
                String studentName = rs.getString("StudentName");
                int marks = rs.getInt("Marks");

                // Determine result (pass or fail) based on marks
                String result = (marks >= 40) ? "Pass" : "Fail";

                // Add row to the table
                model.addRow(new Object[]{studentID, studentName, marks, result});
            }

            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}