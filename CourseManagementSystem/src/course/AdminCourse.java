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
import java.sql.Statement;
import java.awt.event.ActionEvent;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

public class AdminCourse extends JFrame {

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
	public AdminCourse() {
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
				Courses c = new Courses();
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
		btnStudent.setBounds(42, 474, 113, 41);
		panel.add(btnStudent);
		
		JButton btnResult = new JButton("Result");
		btnResult.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AdminResult result = new AdminResult();
        		result.setVisible(true);
        		dispose();
			}
		});
		btnResult.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnResult.setBounds(36, 382, 113, 41);
		panel.add(btnResult);
		
		JLabel lblNewLabel_1 = new JLabel("Your Courses and Modules");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 22));
		lblNewLabel_1.setBounds(410, 32, 301, 49);
		contentPane.add(lblNewLabel_1);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(258, 119, 633, 315);
		contentPane.add(scrollPane);
		
		table = new JTable();
		table.setFont(new Font("Tahoma", Font.PLAIN, 17));
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"CourseID", "CourseName", "ModuleName", "Level"
			}
		));
		scrollPane.setViewportView(table);
		displayData();
		JButton btnNewButton_1 = new JButton("Courses and Modules");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Courses cour = new Courses();
				cour.setVisible(true);
				dispose();
			}
		});
		btnNewButton_1.setFont(new Font("Tahoma", Font.PLAIN, 19));
		btnNewButton_1.setBounds(452, 476, 226, 37);
		contentPane.add(btnNewButton_1);
	}
	public void displayData() {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/suvfinal", "root", "");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * from courseandmodules");
            while (rs.next()) {
                Object[] row = {
                    rs.getString("CourseID"),
                    rs.getString("CourseName"),
                    rs.getString("ModuleName"),
                    rs.getString("Level")
                };
                model.addRow(row);
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	
}