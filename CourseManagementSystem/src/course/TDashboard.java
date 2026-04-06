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
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

public class TDashboard extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	private JTextField textField;
	private JTable table_1;
	private String teacherName;
	private JTable table_2;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					String username = null;
					TDashboard frame = new TDashboard(username);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	/**
	 * Create the frame.
	 * @param teacherName 
	 * @param teacherName 
	 */
	 public TDashboard(String teacherName) {
		this.teacherName = teacherName;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 915, 683);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 204, 204));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(59, 136, 787, 192);
		contentPane.add(scrollPane);
		
		table = new JTable();
		table.setFont(new Font("Tahoma", Font.PLAIN, 17));
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"S.N", "Module Name", "Course Name"
			}
		));
		scrollPane.setViewportView(table);
		displayTeacherData(teacherName);
		JLabel lblNewLabel_1 = new JLabel("The modules for the courses that have been assigned to you are:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 19));
		lblNewLabel_1.setBounds(73, 81, 559, 45);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setBounds(31, 10, 60, 63);
		contentPane.add(lblNewLabel_3);
		Image img2= new ImageIcon(this.getClass().getResource("/TeacherPic.png")).getImage();
		lblNewLabel_3.setIcon(new ImageIcon(img2));
		
		JButton btnNewButton_1 = new JButton("Assign Marks to the Students");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AssignMarks mark = new AssignMarks();
				mark.setVisible(true);
			}
		});
		btnNewButton_1.setFont(new Font("Tahoma", Font.PLAIN, 19));
		btnNewButton_1.setBounds(447, 466, 280, 35);
		contentPane.add(btnNewButton_1);
		
		textField = new JTextField();
		textField.setBounds(173, 26, 86, 27);
		contentPane.add(textField);
		textField.setEditable(false);
		textField.setFont(new Font("Tahoma", Font.BOLD, 15));
		textField.setColumns(10);
		textField.setText(teacherName);
		
		JLabel lblAdmin = new JLabel("Welcome ");
		lblAdmin.setBounds(101, 26, 86, 27);
		contentPane.add(lblAdmin);
		lblAdmin.setFont(new Font("Tahoma", Font.BOLD, 15));
		
		JScrollPane scrollPane_1 = new JScrollPane();
		scrollPane_1.setBounds(59, 354, 319, 270);
		contentPane.add(scrollPane_1);
		
		table_2 = new JTable();
		table_2.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Student Name"
			}
		));
		scrollPane_1.setViewportView(table_2);
		displayEnrolledStudents(teacherName);
	}
	 public void displayTeacherData(String teacherName) {
	        DefaultTableModel model = (DefaultTableModel) table.getModel();
	        try {
	            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/suvfinal", "root", "");
	            String sql = "SELECT * FROM tmodules WHERE TeacherName = ?";
	            PreparedStatement pstmt = con.prepareStatement(sql);
	            pstmt.setString(1, teacherName);
	            ResultSet rs = pstmt.executeQuery();

	            int sn = 1;
	            while (rs.next()) {
	                Object[] row = {
	                    sn++,
	                    rs.getString("ModuleName"),
	                    rs.getString("CourseName"),
	                };
	                model.addRow(row);
	            }

	            con.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	 public void displayEnrolledStudents(String teacherName) {
	        DefaultTableModel model = (DefaultTableModel) table_2.getModel();
	        model.setRowCount(0); // Clear existing rows
	        
	        try {
	            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/suvfinal", "root", "");
	            
	            // Query to fetch students enrolled in courses taught by the teacher
	            String sql = "SELECT ssignup.StudentName FROM ssignup JOIN tmodules ON ssignup.ModuleID = tmodules.ModuleID WHERE tmodules.ModuleID IN (SELECT ModuleID FROM tmodules WHERE TeacherName = ?)";
	            PreparedStatement pstmt = con.prepareStatement(sql);
	            pstmt.setString(1, teacherName);
	            ResultSet rs = pstmt.executeQuery();

	            // Populate the table with student names
	            while (rs.next()) {
	                Object[] row = { rs.getString("StudentName") };
	                model.addRow(row);
	            }

	            con.close();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
}