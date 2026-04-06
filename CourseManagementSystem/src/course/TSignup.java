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
import java.sql.Statement;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class TSignup extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtEmail;
	private JPasswordField txtPass;
	private JTextField txtName;
	private JTextField txtID;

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
	public TSignup() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 524, 540);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 204, 204));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("SignUp");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel.setBounds(248, 71, 86, 40);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Email:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_1.setBounds(112, 209, 55, 31);
		contentPane.add(lblNewLabel_1);
		
		txtEmail = new JTextField();
		txtEmail.setBounds(179, 207, 241, 40);
		contentPane.add(txtEmail);
		txtEmail.setColumns(10);
		
		JLabel lblNewLabel_1_1 = new JLabel("Password:");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_1_1.setBounds(76, 347, 80, 31);
		contentPane.add(lblNewLabel_1_1);
		
		JButton btnNewButton = new JButton("SignUp");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/suvfinal", "root", "");
			        String sql = "INSERT INTO tsignup (TeacherID, TeacherEmail, TeacherName, Password) VALUES (?, ?, ?, ?)";
			        PreparedStatement pstmt = con.prepareStatement(sql);
			        pstmt.setString(1, txtID.getText());
			        pstmt.setString(2, txtEmail.getText());
			        pstmt.setString(3, txtName.getText());
			        pstmt.setString(4, new String(txtPass.getPassword()));
			        pstmt.executeUpdate();
			        System.out.println("Data inserted successfully!");
			        JOptionPane.showMessageDialog(contentPane, "You've successfully signed up!!!", "Success", JOptionPane.INFORMATION_MESSAGE);
			    } catch (Exception r) {
			        r.printStackTrace();
			        JOptionPane.showMessageDialog(contentPane, "Invalid StudentID or Password or UserName", "Error", JOptionPane.ERROR_MESSAGE);
			    }
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnNewButton.setBounds(76, 433, 167, 40);
		contentPane.add(btnNewButton);
		
		txtPass = new JPasswordField();
		txtPass.setBounds(179, 345, 241, 41);
		contentPane.add(txtPass);
		
		JLabel lblNewLabel_1_2 = new JLabel("Username:");
		lblNewLabel_1_2.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_1_2.setBounds(76, 274, 86, 31);
		contentPane.add(lblNewLabel_1_2);
		
		txtName = new JTextField();
		txtName.setColumns(10);
		txtName.setBounds(179, 272, 241, 40);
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
		btnBack.setBounds(292, 433, 112, 40);
		contentPane.add(btnBack);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setBounds(168, 58, 70, 53);
		contentPane.add(lblNewLabel_3);
		Image img= new ImageIcon(this.getClass().getResource("/SignUpPage.png")).getImage();
		lblNewLabel_3.setIcon(new ImageIcon(img));	
		
		JLabel lblNewLabel_1_3 = new JLabel("TeacherID:");
		lblNewLabel_1_3.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_1_3.setBounds(76, 149, 92, 31);
		contentPane.add(lblNewLabel_1_3);
		
		txtID = new JTextField();
		txtID.setColumns(10);
		txtID.setBounds(179, 140, 241, 40);
		contentPane.add(txtID);
	}
}
