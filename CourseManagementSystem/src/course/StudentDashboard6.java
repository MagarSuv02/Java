package course;

import java.awt.EventQueue;
import java.awt.Image;

import javax.swing.ImageIcon;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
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
import javax.swing.JComboBox;

public class StudentDashboard6 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	private JTextField textField_1;
	private JTextField textField;
	private JTextField textField_2;
	private JComboBox<String> comboBox;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					String courseName = null;
					String studentName = null;
					String selectedLevel = null;
					StudentDashboard6 frame = new StudentDashboard6(courseName,studentName,selectedLevel);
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
	 */
	 public StudentDashboard6(String courseName, String studentName, String selectedLevel) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 966, 645);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 204, 204));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(48, 203, 872, 292);
		contentPane.add(scrollPane);
		
		table = new JTable();
		table.setFont(new Font("Tahoma", Font.PLAIN, 17));
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Module ID", "Module Name", "Teacher Name"
			}
		));
		displayModuleInfo(courseName);
		scrollPane.setViewportView(table);
		
		JLabel lblNewLabel_1 = new JLabel("Here are the modules that you have to finish throughout your semesters");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 19));
		lblNewLabel_1.setBounds(49, 148, 620, 45);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setBounds(48, 15, 60, 63);
		contentPane.add(lblNewLabel_3);
		Image img2= new ImageIcon(this.getClass().getResource("/StudentPic.png")).getImage();
		lblNewLabel_3.setIcon(new ImageIcon(img2));
		
		JButton btnResult = new JButton("Logout");
		btnResult.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				MainPage main = new MainPage();
				main.setVisible(true);
				dispose();
			}
		});
		btnResult.setBounds(433, 539, 113, 41);
		contentPane.add(btnResult);
		btnResult.setFont(new Font("Tahoma", Font.BOLD, 15));
		
		JLabel lblAdmin = new JLabel("Welcome ");
		lblAdmin.setBounds(111, 32, 86, 27);
		contentPane.add(lblAdmin);
		lblAdmin.setFont(new Font("Tahoma", Font.BOLD, 15));
		
		JLabel lblNewLabel = new JLabel("CourseName:");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 19));
		lblNewLabel.setBounds(48, 99, 120, 39);
		contentPane.add(lblNewLabel);
		
		textField_1 = new JTextField();
		textField_1.setFont(new Font("Tahoma", Font.PLAIN, 19));
		textField_1.setEditable(false);
		textField_1.setColumns(10);
		textField_1.setBackground(new Color(255, 204, 204));
		textField_1.setBounds(164, 99, 329, 39);
		contentPane.add(textField_1);
		textField_1.setText(courseName);
		
		JLabel lblNewLabel_2 = new JLabel("Level:");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_2.setBounds(764, 15, 65, 33);
		contentPane.add(lblNewLabel_2);
		
		textField = new JTextField();
		textField.setFont(new Font("Tahoma", Font.BOLD, 15));
		textField.setEditable(false);
		textField.setColumns(10);
		textField.setBackground(new Color(255, 204, 204));
		textField.setBounds(183, 32, 204, 27);
		contentPane.add(textField);
		textField.setText(studentName);
		
		textField_2 = new JTextField();
		textField_2.setFont(new Font("Tahoma", Font.BOLD, 15));
		textField_2.setEditable(false);
		textField_2.setColumns(10);
		textField_2.setBackground(new Color(255, 204, 204));
		textField_2.setBounds(820, 15, 86, 33);
		contentPane.add(textField_2);
		textField_2.setText(selectedLevel);
		
		JLabel lblNewLabel_4 = new JLabel("Choose a module:");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_4.setBounds(638, 60, 131, 33);
		contentPane.add(lblNewLabel_4);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setBounds(774, 61, 132, 33);
		contentPane.add(comboBox);
		populateComboBoxWithLevel6Modules();
	}
	 private void displayModuleInfo(String courseName) {
		    try {
		        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/suvfinal", "root", "");
		        String sql = "SELECT * FROM tmodules WHERE CourseName = ?";
		        PreparedStatement pstmt = conn.prepareStatement(sql);
		        pstmt.setString(1, courseName); // Set the courseName parameter in the query
		        ResultSet rs = pstmt.executeQuery();

		        // Create a table model to store the data
		        DefaultTableModel tableModel = new DefaultTableModel();
		        tableModel.addColumn("Module ID");
		        tableModel.addColumn("Module Name");
		        tableModel.addColumn("Teacher Name");

		        // Populate the table model with data from the result set
		        while (rs.next()) {
		            String moduleID = rs.getString("ModuleID");
		            String moduleName = rs.getString("ModuleName");
		            String teacherName = rs.getString("TeacherName");
		            tableModel.addRow(new Object[]{moduleID, moduleName, teacherName});
		        }

		        // Set the table model to the JTable
		        table.setModel(tableModel);

		        // Close the result set, statement, and connection
		        rs.close();
		        pstmt.close();
		        conn.close();
		    } catch (SQLException e) {
		        e.printStackTrace();
		    }
		}
	 private void populateComboBoxWithLevel6Modules() {
	        try {
	            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/suvfinal", "root", "");
	            String sql = "SELECT ModuleName FROM courseandmodules WHERE Level = ?";
	            PreparedStatement pstmt = conn.prepareStatement(sql);
	            pstmt.setString(1, "Level 6"); // Select only level 6 modules
	            ResultSet rs = pstmt.executeQuery();

	            // Populate comboBox with level 6 module names
	            while (rs.next()) {
	                String moduleName = rs.getString("ModuleName");
					comboBox.addItem(moduleName);
	            }

	            // Close the result set, statement, and connection
	            rs.close();
	            pstmt.close();
	            conn.close();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
}