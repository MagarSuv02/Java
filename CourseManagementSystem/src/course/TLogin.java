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
import java.sql.Statement;
import java.awt.event.ActionEvent;
import javax.swing.DefaultComboBoxModel;
import java.awt.Color;

public class TLogin extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtMail;
	private JPasswordField txtPass;
	private String teacherName;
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
	 public TLogin(String teacherName) {
	        this.teacherName = teacherName;
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 462, 402);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 204, 204));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Teacher Login");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel.setBounds(192, 54, 145, 40);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Username:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_1.setBounds(75, 138, 90, 31);
		contentPane.add(lblNewLabel_1);
		
		txtMail = new JTextField();
		txtMail.setBounds(166, 136, 241, 40);
		contentPane.add(txtMail);
		txtMail.setColumns(10);
		
		JLabel lblNewLabel_1_1 = new JLabel("Password:");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_1_1.setBounds(76, 204, 80, 31);
		contentPane.add(lblNewLabel_1_1);
		
		JButton btnNewButton = new JButton("LogIn");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String Email = txtMail.getText();
			    String Password = new String(txtPass.getPassword());
			    if (check(Email, Password)) {
			        JOptionPane.showMessageDialog(contentPane, "You've successfully logged in", "Success", JOptionPane.INFORMATION_MESSAGE);
			        // Pass the username to the TDashboard constructor
			        TDashboard dash = new TDashboard(Email);
			        dash.setVisible(true);
			        dispose(); // Close the login frame
			    } else {
			        JOptionPane.showMessageDialog(contentPane, "Invalid email or password", "Error", JOptionPane.ERROR_MESSAGE);
			    }
            }
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 20));
		btnNewButton.setBounds(137, 291, 167, 40);
		contentPane.add(btnNewButton);
		
		txtPass = new JPasswordField();
		txtPass.setBounds(166, 202, 241, 41);
		contentPane.add(txtPass);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setBounds(111, 40, 70, 66);
		contentPane.add(lblNewLabel_3);
		Image img= new ImageIcon(this.getClass().getResource("/TeacherPic.png")).getImage();
		lblNewLabel_3.setIcon(new ImageIcon(img));
	}
	private boolean check(String Email, String password) {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/suvfinal", "root", "");
            String sql = "SELECT * FROM tsignup WHERE TeacherName = ? AND Password = ?";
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
}
