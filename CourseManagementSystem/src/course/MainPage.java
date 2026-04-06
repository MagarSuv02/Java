package course;

import java.awt.EventQueue;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class MainPage extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private String selectedRole;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainPage frame = new MainPage();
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
	public MainPage() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 599, 377);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 204, 204));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		Image img= new ImageIcon(this.getClass().getResource("/UserPic.png")).getImage();
		
		JLabel lblNewLabel_1 = new JLabel("Welcome User");
		lblNewLabel_1.setBounds(244, 11, 164, 46);
		contentPane.add(lblNewLabel_1);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 18));
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setBackground(new Color(255, 233, 240));
		lblNewLabel.setBounds(198, 0, 53, 65);
		contentPane.add(lblNewLabel);
		lblNewLabel.setIcon(new ImageIcon(img));
		
		JComboBox comboBox = new JComboBox();
		comboBox.setFont(new Font("Tahoma", Font.BOLD, 19));
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Admin", "Teacher", "Student"}));
		comboBox.setBounds(198, 116, 176, 46);
		contentPane.add(comboBox);
		
		JLabel lblNewLabel_2 = new JLabel("Choose your status");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 19));
		lblNewLabel_2.setBounds(198, 75, 200, 28);
		contentPane.add(lblNewLabel_2);
		
		JButton btnNewButton = new JButton("Login");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				selectedRole = (String) comboBox.getSelectedItem();
				openLogin();
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton.setBounds(221, 198, 129, 46);
		contentPane.add(btnNewButton);
		
		JLabel lblNewLabel_3 = new JLabel("Don't have an account? Sign in through this");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 17));
		lblNewLabel_3.setBounds(43, 269, 389, 28);
		contentPane.add(lblNewLabel_3);
		
		JButton btnNewButton_1 = new JButton("SignIn");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				selectedRole = (String) comboBox.getSelectedItem();
				openSignup();
			}
		});
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 17));
		btnNewButton_1.setBounds(430, 269, 102, 28);
		contentPane.add(btnNewButton_1);
	}
	 private void openSignup() {
	        System.out.println("Selected Role: " + selectedRole);
	        if ("Admin".equals(selectedRole)) {
	        	JOptionPane.showMessageDialog(contentPane, "You cannot Signup as an Admin", "Error", JOptionPane.ERROR_MESSAGE);
	        } else if ("Teacher".equals(selectedRole)) {
	            TSignup teach = new TSignup();
	            teach.setVisible(true);
	        } else if("Student".equals(selectedRole)) {
	        	SSignUp sign = new SSignUp();
	            sign.setVisible(true);
	        }
	    }
	 private void openLogin() {
		 System.out.println("Selected Role: " + selectedRole);
	        if ("Admin".equals(selectedRole)) {
	            ALogin admin = new ALogin();
	            admin.setVisible(true);
	        } else if ("Teacher".equals(selectedRole)) {
	            TLogin teach = new TLogin(null);
	            teach.setVisible(true);
	        } else if("Student".equals(selectedRole)) {
	        	SLogin sign = new SLogin();
	            sign.setVisible(true);
	        }
	 }
}
