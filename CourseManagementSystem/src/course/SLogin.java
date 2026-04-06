package course;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashSet;
import java.util.Set;

import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import java.awt.Color;

public class SLogin extends JFrame {
    
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtMail;
    private JPasswordField txtPass;
    private JComboBox<String> comboBox;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    SLogin frame = new SLogin();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     * @param selectedCourse 
     */
    public SLogin() {
        setTitle("Course Management System");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 528, 450);
        contentPane = new JPanel();
        contentPane.setBackground(new Color(255, 204, 204));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblNewLabel = new JLabel("Student Login");
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblNewLabel.setBounds(192, 52, 145, 40);
        contentPane.add(lblNewLabel);

        JLabel lblNewLabel_1 = new JLabel("StudentName:");
        lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
        lblNewLabel_1.setBounds(31, 138, 117, 31);
        contentPane.add(lblNewLabel_1);

        txtMail = new JTextField();
        txtMail.setBounds(166, 137, 241, 40);
        contentPane.add(txtMail);
        txtMail.setColumns(10);
        
        comboBox = new JComboBox<String>();
        comboBox.setFont(new Font("Tahoma", Font.BOLD, 20));
        comboBox.setBounds(122, 264, 206, 40);
        contentPane.add(comboBox);
        
        JComboBox comboLevel = new JComboBox();
        comboLevel.setFont(new Font("Tahoma", Font.PLAIN, 18));
        comboLevel.setModel(new DefaultComboBoxModel(new String[] { "4", "5", "6" }));
        comboLevel.setBounds(388, 270, 38, 31);
        contentPane.add(comboLevel);
        
        fetchFromTable();

        JLabel lblNewLabel_1_1 = new JLabel("Password:");
        lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
        lblNewLabel_1_1.setBounds(58, 204, 98, 31);
        contentPane.add(lblNewLabel_1_1);

        JButton btnNewButton = new JButton("LogIn");
        btnNewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String studentName = txtMail.getText(); // Retrieve student name
                String password = new String(txtPass.getPassword());
                String selectedLevel = (String) comboLevel.getSelectedItem();
                String selectedCourse = (String) comboBox.getSelectedItem();
                if (check(studentName, password)) {
                    switch (selectedLevel) {
                        case "4":
                            StudentDashboard4 dashboard4 = new StudentDashboard4(selectedCourse,studentName,selectedLevel);
                            dashboard4.setVisible(true);
                            break;
                        case "5":
                            StudentDashboard5 dashboard5 = new StudentDashboard5(selectedCourse,studentName,selectedLevel);
                            dashboard5.setVisible(true);
                            break;
                        case "6":
                            StudentDashboard6 dashboard6 = new StudentDashboard6(selectedCourse,studentName,selectedLevel);
                            dashboard6.setVisible(true);
                            break;
                        default:
                    }
                    dispose();
                    
                    JOptionPane.showMessageDialog(contentPane, "You've successfully logged in", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(contentPane, "Invalid email or password", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 20));
        btnNewButton.setBounds(161, 318, 167, 40);
        contentPane.add(btnNewButton);

        txtPass = new JPasswordField();
        txtPass.setBounds(166, 202, 241, 41);
        contentPane.add(txtPass);

        JLabel lblNewLabel_3 = new JLabel("");
        lblNewLabel_3.setBounds(112, 26, 70, 66);
        contentPane.add(lblNewLabel_3);
        ImageIcon img = new ImageIcon(this.getClass().getResource("/LoginPage.png"));
        lblNewLabel_3.setIcon(img);


        JLabel lblNewLabel_2_1 = new JLabel("Level");
        lblNewLabel_2_1.setFont(new Font("Tahoma", Font.PLAIN, 17));
        lblNewLabel_2_1.setBounds(340, 274, 38, 22);
        contentPane.add(lblNewLabel_2_1);
        
        JLabel lblNewLabel_2 = new JLabel("Course:");
        lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 17));
        lblNewLabel_2.setBounds(58, 265, 57, 31);
        contentPane.add(lblNewLabel_2);
    }

    private boolean check(String Email, String password) {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/suvfinal", "root", "");
            String sql = "SELECT * FROM ssignup WHERE StudentName = ? AND Password = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, Email);
            pstmt.setString(2, password);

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
            // Add unique course names to the combo box
            for (String course : dataSet) {
                comboBox.addItem(course);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dataSet;
    }
}
