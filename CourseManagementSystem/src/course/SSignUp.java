package course;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import java.awt.Image;

import javax.swing.ImageIcon;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JPasswordField;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.awt.event.ActionEvent;
import javax.swing.DefaultComboBoxModel;
import java.awt.Color;

public class SSignUp extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtID;
	private JPasswordField txtPass;
	private JTextField txtName;
	private JComboBox<String> comboBox;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SSignUp frame = new SSignUp();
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
	public SSignUp() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 524, 540);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 204, 204));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("SignUp");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel.setBounds(239, 23, 86, 40);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Student ID:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_1.setBounds(76, 109, 100, 31);
		contentPane.add(lblNewLabel_1);
		
		txtID = new JTextField();
		txtID.setFont(new Font("Tahoma", Font.PLAIN, 17));
		txtID.setBounds(179, 107, 241, 40);
		contentPane.add(txtID);
		txtID.setColumns(10);
		
		JLabel lblNewLabel_1_1 = new JLabel("Password:");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_1_1.setBounds(76, 249, 80, 31);
		contentPane.add(lblNewLabel_1_1);
		
		comboBox = new JComboBox<String>();
		comboBox.setFont(new Font("Tahoma", Font.BOLD, 20));
		comboBox.setBounds(89, 341, 331, 55);
		contentPane.add(comboBox);
		    Set<String> dataSet = fetchFromTable();
		    for (String course : dataSet) {
		        comboBox.addItem(course);
		    }
		JLabel lblNewLabel_2 = new JLabel("Select your course");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 21));
		lblNewLabel_2.setBounds(159, 299, 204, 31);
		contentPane.add(lblNewLabel_2);
		
		JButton btnNewButton = new JButton("SignUp");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
                try {
                    String selectedCourse = (String) comboBox.getSelectedItem();
                    
                    Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/suvfinal", "root", "");
                    String moduleID = getModuleID(selectedCourse, con); // Get ModuleID for the selected course
                    String sql = "INSERT INTO ssignup (UserID, StudentName, Password, CourseName, ModuleID) VALUES (?, ?, ?, ?, ?)";
                    PreparedStatement pstmt = con.prepareStatement(sql);
                    pstmt.setString(1, txtID.getText());
                    pstmt.setString(2, txtName.getText());
                    pstmt.setString(3, new String(txtPass.getPassword()));
                    pstmt.setString(4, selectedCourse);
                    pstmt.setString(5, moduleID); // Insert ModuleID along with other details
                    pstmt.executeUpdate();
                    System.out.println("Data inserted successfully!");
                    JOptionPane.showMessageDialog(contentPane, "You've successfully signed up!!!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    con.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(contentPane, "Invalid StudentID or Password or UserName", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnNewButton.setBounds(78, 424, 167, 40);
		contentPane.add(btnNewButton);
		
		txtPass = new JPasswordField();
		txtPass.setFont(new Font("Tahoma", Font.PLAIN, 17));
		txtPass.setBounds(169, 247, 241, 41);
		contentPane.add(txtPass);
		
		JLabel lblNewLabel_1_2 = new JLabel("StudentName:");
		lblNewLabel_1_2.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_1_2.setBounds(61, 181, 112, 31);
		contentPane.add(lblNewLabel_1_2);
		
		txtName = new JTextField();
		txtName.setFont(new Font("Tahoma", Font.PLAIN, 17));
		txtName.setColumns(10);
		txtName.setBounds(181, 177, 273, 40);
		contentPane.add(txtName);
		
		JButton btnBack = new JButton("Back");
		btnBack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				MainPage main = new MainPage();
				main.setVisible(true);
				dispose();
			}
		});
		btnBack.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnBack.setBounds(298, 424, 112, 40);
		contentPane.add(btnBack);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setBounds(159, 11, 70, 66);
		contentPane.add(lblNewLabel_3);
		Image img= new ImageIcon(this.getClass().getResource("/SignUpPage.png")).getImage();
		lblNewLabel_3.setIcon(new ImageIcon(img));	
	}
	private Set<String> fetchFromTable() {
	    Set<String> dataSet = new HashSet<>();
	    Connection con;
	    Statement stmt;
	    ResultSet rs;
	    try {
	        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/suvfinal", "root", "");

	        // Execute query to retrieve data
	        String sql = "SELECT CourseName FROM courseandmodules";
	        stmt = con.createStatement();
	        rs = stmt.executeQuery(sql);

	        // Process the result set
	        while (rs.next()) {
	            String data = rs.getString("CourseName");
	            dataSet.add(data);
	        }
	        
	        // Clear combo box before adding items
	        comboBox.removeAllItems();
	        
	        // Add unique course names to the combo box
	        for (String course : dataSet) {
	            comboBox.addItem(course);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return dataSet;
	}
	private String getModuleID(String courseName, Connection con) throws SQLException {
        String moduleID = null;
        PreparedStatement pstmt;
        ResultSet rs;
        String sql = "SELECT ModuleID FROM tmodules WHERE CourseName = ?";
        pstmt = con.prepareStatement(sql);
        pstmt.setString(1, courseName);
        rs = pstmt.executeQuery();
        if (rs.next()) {
            moduleID = rs.getString("ModuleID");
        }
        return moduleID;
    }
}
