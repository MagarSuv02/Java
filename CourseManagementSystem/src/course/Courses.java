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
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Courses extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtCourseID;
	private JTextField txtCourseName;
	private JTable table;
	private JTextField txtModuleID;
	private JTextField txtModuleName;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AdminDashboard frame = new AdminDashboard();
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
	public Courses() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 966, 662);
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
		
		JButton btnStudent = new JButton("Result");
		btnStudent.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AdminResult result = new AdminResult();
        		result.setVisible(true);
        		dispose();
			}
		});
		btnStudent.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnStudent.setBounds(42, 384, 113, 41);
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
		btnResult.setBounds(42, 471, 113, 41);
		panel.add(btnResult);
		
		JLabel lblNewLabel_1 = new JLabel("Courses");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 19));
		lblNewLabel_1.setBounds(549, 34, 81, 41);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Course ID:");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_2.setBackground(new Color(230, 230, 250));
		lblNewLabel_2.setBounds(225, 99, 94, 41);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setBounds(474, 11, 65, 64);
		contentPane.add(lblNewLabel_3);
		Image img2= new ImageIcon(this.getClass().getResource("/CoursePic.png")).getImage();
		lblNewLabel_3.setIcon(new ImageIcon(img2));
		
		txtCourseID = new JTextField();
		txtCourseID.setBounds(315, 99, 124, 41);
		contentPane.add(txtCourseID);
		txtCourseID.setColumns(10);
		
		JLabel lblNewLabel_2_1 = new JLabel("Course Name:");
		lblNewLabel_2_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_2_1.setBackground(new Color(230, 230, 250));
		lblNewLabel_2_1.setBounds(487, 99, 124, 41);
		contentPane.add(lblNewLabel_2_1);
		
		txtCourseName = new JTextField();
		txtCourseName.setColumns(10);
		txtCourseName.setBounds(621, 102, 283, 41);
		contentPane.add(txtCourseName);
		
		JComboBox comboLevel = new JComboBox();
		comboLevel.setModel(new DefaultComboBoxModel(new String[] {"4", "5", "6"}));
		comboLevel.setFont(new Font("Tahoma", Font.PLAIN, 18));
		comboLevel.setBounds(861, 189, 46, 41);
		contentPane.add(comboLevel);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(240, 321, 664, 227);
		contentPane.add(scrollPane);
		
		table = new JTable();
		table.setFont(new Font("Tahoma", Font.PLAIN, 15));
		table.addMouseListener(new MouseAdapter() {
		 	@Override
		 	public void mouseClicked(MouseEvent e) {
		 		//Displays selected Row in the textFields
		 		int i=table.getSelectedRow();
		 		TableModel model=table.getModel();
		 		txtCourseID.setText(model.getValueAt(i, 1).toString());
		 		txtCourseName.setText(model.getValueAt(i, 2).toString());
		 		txtModuleID.setText(model.getValueAt(i,3).toString());
		 		txtModuleName.setText(model.getValueAt(i, 4).toString());
		 		comboLevel.setToolTipText(model.getValueAt(i, 5).toString());
		 	}
		 });
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"S.N", "Course ID", "Course Name", "ModuleID", "ModuleName", "Level"
			}
		));
		scrollPane.setViewportView(table);
		
		JButton btnNewButton_1 = new JButton("Add Courses/Modules");
		btnNewButton_1.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
	                if (checkID(txtCourseID.getText())) {
	                	String query = "insert into courseandmodules (CourseID, CourseName,ModuleID,ModuleName,Level) values('"+txtCourseID.getText()+"','"+txtCourseName.getText()+"','"+txtModuleID.getText()+"','"+txtModuleName.getText()+"','"+comboLevel.getSelectedItem()+"');";
		                excecuteSQLQuery(query,"The course and modules were inserted in table");
	                	JOptionPane.showMessageDialog(contentPane, "You've successfully assigned the module", "Success", JOptionPane.INFORMATION_MESSAGE);
	                } else {
	                	JOptionPane.showMessageDialog(contentPane, "The course name is different", "Error", JOptionPane.ERROR_MESSAGE);
	                }
				}
		});
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnNewButton_1.setBounds(225, 258, 217, 32);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_1_1 = new JButton("Update Courses/Modules");
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String query = "update `courseandmodules` set `CourseID`='"+txtCourseID.getText()+"',`CourseName`='"+txtCourseName.getText()+"',`ModuleName`='"+txtModuleName.getText()+"',`ModuleID`='"+txtModuleID.getText()+"',`Level`='"+comboLevel.getSelectedItem()+"' where `CourseID`='"+txtCourseID.getText()+"'";
				excecuteSQLQuery(query,"Updated");
			}
		});
		btnNewButton_1_1.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnNewButton_1_1.setBounds(452, 258, 242, 32);
		contentPane.add(btnNewButton_1_1);
		
		JButton btnNewButton_1_2 = new JButton("Delete Course/Modules");
		btnNewButton_1_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 int selectedRow = table.getSelectedRow();
			        if (selectedRow != -1) { // Ensure a row is selected
			            // Get data from selected row
			        	int sn = (int) table.getValueAt(selectedRow, 0);

			            // Construct delete query
			            String query = "DELETE FROM courseandmodules WHERE `SN` = " + sn;
			            excecuteSQLQuery(query, "The course was deleted from table");
			        } else {
			            JOptionPane.showMessageDialog(null, "Please select a row to delete.");
			        }
			}
		});
		btnNewButton_1_2.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnNewButton_1_2.setBounds(704, 258, 223, 32);
		contentPane.add(btnNewButton_1_2);
		
		JLabel lblNewLabel_2_3 = new JLabel("Module ID:");
		lblNewLabel_2_3.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_2_3.setBackground(new Color(230, 230, 250));
		lblNewLabel_2_3.setBounds(225, 185, 94, 41);
		contentPane.add(lblNewLabel_2_3);
		
		JLabel lblNewLabel_2_1_1 = new JLabel("Module Name:");
		lblNewLabel_2_1_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_2_1_1.setBackground(new Color(230, 230, 250));
		lblNewLabel_2_1_1.setBounds(448, 185, 124, 41);
		contentPane.add(lblNewLabel_2_1_1);
		
		txtModuleID = new JTextField();
		txtModuleID.setColumns(10);
		txtModuleID.setBounds(315, 185, 124, 41);
		contentPane.add(txtModuleID);
		
		txtModuleName = new JTextField();
		txtModuleName.setColumns(10);
		txtModuleName.setBounds(565, 188, 230, 41);
		contentPane.add(txtModuleName);
		
		JLabel lblNewLabel_2_2_1 = new JLabel("Level:");
		lblNewLabel_2_2_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_2_2_1.setBackground(new Color(230, 230, 250));
		lblNewLabel_2_2_1.setBounds(805, 185, 46, 41);
		contentPane.add(lblNewLabel_2_2_1);
		
		
		Show_Users_In_JTable();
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
	public ArrayList<Users> getUsersList(){
		ArrayList<Users> usersList = new ArrayList<Users>();
		Connection connection = getConnection();
		String query= "SELECT * FROM `courseandmodules`";
		Statement st;
		ResultSet rs;
		try {
			st=connection.createStatement();
			rs=st.executeQuery(query);
			Users users;
			while(rs.next()) {
				users = new Users(rs.getInt("SN"),rs.getInt("CourseID"),rs.getString("CourseName"),rs.getString("ModuleID"),rs.getString("ModuleName"),rs.getString("Level"));
				usersList.add(users);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return usersList;
	}
	public void Show_Users_In_JTable() {
		ArrayList<Users> list=getUsersList();
		DefaultTableModel model = (DefaultTableModel)table.getModel();
		Object[] row = new Object[6];
		for(int i = 0; i<list.size();i++) {
			row[0]=list.get(i).getSN();
			row[1]=list.get(i).getCourse_ID();
			row[2]=list.get(i).getCourse_Name();
			row[3]=list.get(i).getModule_ID();
			row[4]=list.get(i).getModule_Name();
			row[5]=list.get(i).getLevel();
			model.addRow(row);
		}
		}
	public void excecuteSQLQuery(String query,String message) {
		Connection con = getConnection();
		Statement st;
		try {
			st = con.createStatement();
			if(st.executeUpdate(query)==1) {
				//Refresh table to show the data after buttons are pressed
				DefaultTableModel model = (DefaultTableModel)table.getModel();
				model.setRowCount(0);
				Show_Users_In_JTable();
				JOptionPane.showMessageDialog(null,message);
			}else {
				JOptionPane.showMessageDialog(null,message);
			}
		}catch(Exception ex) {
			ex.printStackTrace();
	}
	}
	private boolean checkID(String check) {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/suvfinal", "root", "");
            String sql = "SELECT * FROM courseandmodules WHERE CourseID = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, check);
            ResultSet rs = pstmt.executeQuery();

            // Check if any record is retrieved
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}