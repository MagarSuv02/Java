package course;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class AdminDashboard extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JLabel lblTotalStudents;
    private JLabel lblTotalTeachers;
    private JTable table;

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

    public AdminDashboard() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 966, 645);
        contentPane = new JPanel();
        contentPane.setBackground(new Color(255, 204, 204));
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
        btnNewButton.setBounds(42, 109, 120, 41);
        panel.add(btnNewButton);
        btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 15));

        JLabel lblNewLabel = new JLabel("");
        lblNewLabel.setBounds(64, 11, 60, 63);
        panel.add(lblNewLabel);
        Image img = new ImageIcon(this.getClass().getResource("/AdminPic.png")).getImage();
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
        btnStudent.setBounds(36, 475, 113, 41);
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
        btnResult.setBounds(36, 389, 113, 41);
        panel.add(btnResult);

        // Labels to display total students and teachers count
        lblTotalStudents = new JLabel("");
        lblTotalStudents.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 27));
        lblTotalStudents.setBounds(252, 39, 266, 248);
        contentPane.add(lblTotalStudents);

        lblTotalTeachers = new JLabel("");
        lblTotalTeachers.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 27));
        lblTotalTeachers.setBounds(592, 39, 285, 248);
        contentPane.add(lblTotalTeachers);
        
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(240, 334, 664, 213);
        contentPane.add(scrollPane);
        
        table = new JTable();
        scrollPane.setViewportView(table);
        table.setModel(new DefaultTableModel(
        	new Object[][] {
        	},
        	new String[] {
        		"ModuleID", "CourseName", "ModuleName", "TeacherName"
        	}
        ));
        displayData();
        // Fetch and display total students and teachers count
        fetchAndDisplayCounts();
    }

    private void fetchAndDisplayCounts() {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/suvfinal", "root", "");
            Statement stmt = conn.createStatement();

            // Count students
            ResultSet studentResult = stmt.executeQuery("SELECT COUNT(*) AS student_count FROM ssignup");
            if (studentResult.next()) {
                int studentCount = studentResult.getInt("student_count");
                lblTotalStudents.setText("Total Students: " + studentCount);
            }

            // Count teachers
            ResultSet teacherResult = stmt.executeQuery("SELECT COUNT(*) AS teacher_count FROM tsignup");
            if (teacherResult.next()) {
                int teacherCount = teacherResult.getInt("teacher_count");
                lblTotalTeachers.setText("Total Teachers: " + teacherCount);
            }

            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void displayData() {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/suvfinal", "root", "");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * from tmodules");
            while (rs.next()) {
                Object[] row = {
                    rs.getString("ModuleID"),
                    rs.getString("CourseName"),
                    rs.getString("ModuleName"),
                    rs.getString("TeacherName")
                };
                model.addRow(row);
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
