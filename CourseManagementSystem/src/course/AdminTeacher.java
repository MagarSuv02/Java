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
import java.sql.Statement;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTextField;
import javax.swing.JScrollBar;

public class AdminTeacher extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	private JTextField txtID;
	private JTextField txtTeacherName;
	private JTextField txtModuleName;
	private JTextField txtCourseName;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AdminTeacher frame = new AdminTeacher();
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
	public AdminTeacher() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 980, 628);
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
				AdminDashboard addash = new AdminDashboard();
				addash.setVisible(true);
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
		btnTeachers.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnTeachers.setBounds(42, 285, 113, 41);
		panel.add(btnTeachers);
		
		JButton btnStudent = new JButton("Result");
		btnStudent.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AdminResult res = new AdminResult();
				res.setVisible(true);
				dispose();
			}
		});
		btnStudent.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnStudent.setBounds(42, 364, 120, 41);
		panel.add(btnStudent);
		
		JButton btnResult = new JButton("Logout");
		btnResult.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				MainPage main = new MainPage();
        		main.setVisible(true);
        		dispose();
			}
		});
		btnResult.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnResult.setBounds(42, 453, 113, 41);
		panel.add(btnResult);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(241, 280, 680, 298);
		contentPane.add(scrollPane);
		
		table = new JTable();
		table.setFont(new Font("Tahoma", Font.PLAIN, 16));
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"ModuleID", "CourseName", "Module Name", "Teacher Name"
			}
		));
		scrollPane.setViewportView(table);
		
		JLabel lblNewLabel_1 = new JLabel("Assigning Teachers");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 19));
		lblNewLabel_1.setBounds(507, 47, 188, 36);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setBounds(437, 28, 60, 63);
		contentPane.add(lblNewLabel_2);
		Image img2= new ImageIcon(this.getClass().getResource("/TeacherPic.png")).getImage();
		lblNewLabel_2.setIcon(new ImageIcon(img2));
		
		JLabel lblNewLabel_3 = new JLabel("Module ID:");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_3.setBounds(241, 110, 91, 30);
		contentPane.add(lblNewLabel_3);
		
		txtID = new JTextField();
		txtID.setBounds(329, 112, 118, 30);
		contentPane.add(txtID);
		txtID.setColumns(10);
		
		JLabel lblNewLabel_3_1 = new JLabel("Module Name:");
		lblNewLabel_3_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_3_1.setBounds(470, 110, 118, 30);
		contentPane.add(lblNewLabel_3_1);
		
		txtTeacherName = new JTextField();
		txtTeacherName.setColumns(10);
		txtTeacherName.setBounds(824, 113, 118, 30);
		contentPane.add(txtTeacherName);
		
		txtModuleName = new JTextField();
		txtModuleName.setColumns(10);
		txtModuleName.setBounds(577, 113, 118, 30);
		contentPane.add(txtModuleName);
		
		JLabel lblNewLabel_3_1_1 = new JLabel("Teacher Name:");
		lblNewLabel_3_1_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_3_1_1.setBounds(714, 110, 118, 30);
		contentPane.add(lblNewLabel_3_1_1);
		
		JLabel lblNewLabel_4 = new JLabel("Modules that have been assigned to the teachers:");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.PLAIN, 17));
		lblNewLabel_4.setBounds(241, 235, 386, 35);
		contentPane.add(lblNewLabel_4);
		
		JButton btnNewButton_1 = new JButton("Add");
		btnNewButton_1.addActionListener(new ActionListener() {
			 public void actionPerformed(ActionEvent e) {
	                String moduleID = txtID.getText();
	                String courseName = txtCourseName.getText();
	                String moduleName = txtModuleName.getText();
	                String teacherName = txtTeacherName.getText();
	                if (check(moduleID, courseName, moduleName) && checkTeacherName(teacherName)) {
	                    String query1 = "insert into tmodules values('" + moduleID + "','" + courseName + "','" + moduleName + "','" + teacherName + "');";
	                    String query2 = "insert into tcoursemodules values('" + courseName + "','" + moduleID + "');";
	                    excecuteSQLQuery(query1);
	                    excecuteSQLQuery(query2);
	                    JOptionPane.showMessageDialog(contentPane, "You've successfully assigned the module", "Success", JOptionPane.INFORMATION_MESSAGE);
	                } else {
	                    JOptionPane.showMessageDialog(contentPane, "You've failed to assign the module", "Error", JOptionPane.ERROR_MESSAGE);
	                }
	            }
		});
		btnNewButton_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnNewButton_1.setBounds(405, 202, 92, 36);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_1_1 = new JButton("Delete");
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
                String moduleID = txtID.getText();
                String query1 = "delete from `tmodules` where `ModuleID` = '" + moduleID + "'";
                String query2 = "delete from `course_modules` where `ModuleID` = '" + moduleID + "'";
                excecuteSQLQuery(query1);
                excecuteSQLQuery(query2);
            }
		});
		btnNewButton_1_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnNewButton_1_1.setBounds(602, 202, 93, 36);
		contentPane.add(btnNewButton_1_1);
		
		JLabel lblNewLabel_3_1_2 = new JLabel("Course Name:");
		lblNewLabel_3_1_2.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_3_1_2.setBounds(241, 162, 118, 30);
		contentPane.add(lblNewLabel_3_1_2);
		
		txtCourseName = new JTextField();
		txtCourseName.setColumns(10);
		txtCourseName.setBounds(350, 165, 190, 30);
		contentPane.add(txtCourseName);
		
	}
	public Connection getConnection() {
		Connection con;
		try{
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/suvfinal", "root", "");
            return con;
		}catch(Exception e) {
            e.printStackTrace();
            return null;
        }
	}
	private boolean check(String moduleID,  String courseName,String moduleName) {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/suvfinal", "root", "");
            String sql = "SELECT * FROM courseandmodules WHERE ModuleID = ? AND CourseName = ? AND ModuleName = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, moduleID);
            pstmt.setString(2, courseName);
            pstmt.setString(3, moduleName);
            ResultSet rs = pstmt.executeQuery();

            // Check if any record is retrieved
            if (rs.next()) {
                // Authentication successful
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Authentication failed
        return false;
    }
	public ArrayList<TeachModule> getUsersList(){
		ArrayList<TeachModule> moduleusersList = new ArrayList<TeachModule>();
		Connection connection = getConnection();
		String query= "SELECT * FROM `tmodules`";
		Statement st;
		ResultSet rs;
		try {
			st=connection.createStatement();
			rs=st.executeQuery(query);
			TeachModule moduleusers;
			while(rs.next()) {
				moduleusers = new TeachModule(rs.getString("ModuleID"),rs.getString("CourseName"),rs.getString("ModuleName"),rs.getString("TeacherName"));
				moduleusersList.add(moduleusers);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return moduleusersList;
	}

	public void Show_Users_In_JTable() {
		ArrayList<TeachModule> list=getUsersList();
		DefaultTableModel model = (DefaultTableModel)table.getModel();
		Object[] row = new Object[4];
		for(int i = 0; i<list.size();i++) {
			row[0]=list.get(i).getModule_ID();
			row[1]=list.get(i).getCourse_Name();
			row[2]=list.get(i).getModule_Name();
			row[3]=list.get(i).getTeacherName();
			model.addRow(row);
		}
		}
	public void excecuteSQLQuery(String... queries) {
	    Connection con = getConnection();
	    Statement st;
	    try {
	        st = con.createStatement();
	        for (String query : queries) {
	            if (st.executeUpdate(query) == 1) {
	                // Refresh table to show the data after buttons are pressed
	                DefaultTableModel model = (DefaultTableModel) table.getModel();
	                model.setRowCount(0);
	            } else {
	                JOptionPane.showMessageDialog(contentPane, "You've failed to edit the module", "Error", JOptionPane.ERROR_MESSAGE);
	            }
	        }
	        Show_Users_In_JTable();
	    } catch (Exception ex) {
	        ex.printStackTrace();
	    }
	}
	 private boolean checkTeacherName(String TeacherName) {
	        try {
	            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/suvfinal", "root", "");
	            String sql = "SELECT * FROM tsignup WHERE TeacherName = ?";
	            PreparedStatement pstmt = conn.prepareStatement(sql);
	            pstmt.setString(1, TeacherName);
	            ResultSet rs = pstmt.executeQuery();

	            // Check if any record is retrieved
	            return rs.next();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return false;
	    }
}