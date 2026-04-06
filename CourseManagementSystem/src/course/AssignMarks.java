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

public class AssignMarks extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	private JTextField txtID;
	private JTextField txtMarks;
	private JTextField txtModuleName;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AssignMarks frame = new AssignMarks();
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
	public AssignMarks() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 900, 532);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 204, 204));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		Image img= new ImageIcon(this.getClass().getResource("/AdminPic.png")).getImage();
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(338, 169, 493, 298);
		contentPane.add(scrollPane);
		
		table = new JTable();
		table.setFont(new Font("Tahoma", Font.PLAIN, 16));
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"StudentID", "StudentName", "Marks"
			}
		));
		scrollPane.setViewportView(table);
		
		JLabel lblNewLabel_1 = new JLabel("Assigning Marks");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 19));
		lblNewLabel_1.setBounds(363, 72, 165, 36);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setBounds(288, 45, 60, 63);
		contentPane.add(lblNewLabel_2);
		Image img2= new ImageIcon(this.getClass().getResource("/TeacherPic.png")).getImage();
		lblNewLabel_2.setIcon(new ImageIcon(img2));
		
		JLabel lblNewLabel_3 = new JLabel("Student ID:");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_3.setBounds(47, 168, 91, 30);
		contentPane.add(lblNewLabel_3);
		
		txtID = new JTextField();
		txtID.setBounds(144, 169, 118, 30);
		contentPane.add(txtID);
		txtID.setColumns(10);
		
		JLabel lblNewLabel_3_1 = new JLabel("Student Name:");
		lblNewLabel_3_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_3_1.setBounds(47, 229, 118, 30);
		contentPane.add(lblNewLabel_3_1);
		
		txtMarks = new JTextField();
		txtMarks.setColumns(10);
		txtMarks.setBounds(114, 288, 51, 30);
		contentPane.add(txtMarks);
		
		txtModuleName = new JTextField();
		txtModuleName.setColumns(10);
		txtModuleName.setBounds(166, 230, 133, 30);
		contentPane.add(txtModuleName);
		
		JLabel lblNewLabel_3_1_1 = new JLabel("Marks:");
		lblNewLabel_3_1_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_3_1_1.setBounds(47, 287, 60, 30);
		contentPane.add(lblNewLabel_3_1_1);
		
		JLabel lblNewLabel_4 = new JLabel("Students and their marks");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.PLAIN, 17));
		lblNewLabel_4.setBounds(308, 121, 191, 35);
		contentPane.add(lblNewLabel_4);
		
		JButton btnNewButton_1 = new JButton("Assign");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String moduleID = txtID.getText();
                String moduleName = txtModuleName.getText();
                if (check(moduleID, moduleName)) {
                	String query = "insert into smarks values('"+txtID.getText()+"','"+txtModuleName.getText()+"','"+txtMarks.getText()+"');";
	                excecuteSQLQuery(query);
                	JOptionPane.showMessageDialog(contentPane, "You've successfully assigned the module", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                	JOptionPane.showMessageDialog(contentPane, "You've failed to assign the module", "Error", JOptionPane.ERROR_MESSAGE);
                }
			}
		});
		btnNewButton_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnNewButton_1.setBounds(195, 284, 92, 36);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_1_1 = new JButton("Delete");
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String query = "delete from `smarks` where `StudentID` = '"+txtID.getText()+"'";
	            excecuteSQLQuery(query);
			}
		});
		btnNewButton_1_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnNewButton_1_1.setBounds(194, 355, 93, 36);
		contentPane.add(btnNewButton_1_1);
		
		JButton btnNewButton_1_2 = new JButton("Update");
		btnNewButton_1_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String query = "update `smarks` set `StudentID`='"+txtID.getText()+"',`StudentName`='"+txtModuleName.getText()+"',`Marks`='"+txtMarks.getText()+"' where `StudentID`='"+txtID.getText()+"'";
				excecuteSQLQuery(query);
			}
		});
		btnNewButton_1_2.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnNewButton_1_2.setBounds(47, 355, 92, 36);
		contentPane.add(btnNewButton_1_2);
		
		JButton btnNewButton_1_1_1 = new JButton("Back");
		btnNewButton_1_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TDashboard dash = new TDashboard(null);
				dash.setVisible(true);
				dispose();
				}
		});
		btnNewButton_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnNewButton_1_1_1.setBounds(126, 414, 93, 36);
		contentPane.add(btnNewButton_1_1_1);
		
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
	private boolean check(String StudentID,  String StudentName) {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/suvfinal", "root", "");
            String sql = "SELECT * FROM ssignup WHERE UserID = ? AND StudentName = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, StudentID);
            pstmt.setString(2, StudentName);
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
	public ArrayList<assignMark> getUsersList(){
		ArrayList<assignMark> moduleusersList = new ArrayList<assignMark>();
		Connection connection = getConnection();
		String query= "SELECT * FROM `smarks`";
		Statement st;
		ResultSet rs;
		try {
			st=connection.createStatement();
			rs=st.executeQuery(query);
			assignMark moduleusers;
			while(rs.next()) {
				moduleusers = new assignMark(rs.getString("StudentID"),rs.getString("StudentName"),rs.getInt("Marks"));
				moduleusersList.add(moduleusers);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return moduleusersList;
	}

	public void Show_Users_In_JTable() {
		ArrayList<assignMark> list=getUsersList();
		DefaultTableModel model = (DefaultTableModel)table.getModel();
		Object[] row = new Object[3];
		for(int i = 0; i<list.size();i++) {
			row[0]=list.get(i).getStudent_ID();
			row[1]=list.get(i).getStudent_Name();
			row[2]=list.get(i).getMarks();
			model.addRow(row);
		}
		}
	public void excecuteSQLQuery(String query) {
		Connection con = getConnection();
		Statement st;
		try {
			st = con.createStatement();
			if(st.executeUpdate(query)==1) {
				//Refresh table to show the data after buttons are pressed
				DefaultTableModel model = (DefaultTableModel)table.getModel();
				model.setRowCount(0);
			}else {
				JOptionPane.showMessageDialog(contentPane, "You've failed to edit the module", "Error", JOptionPane.ERROR_MESSAGE);
			}

			Show_Users_In_JTable();
		}catch(Exception ex) {
			ex.printStackTrace();
	}
	}
}