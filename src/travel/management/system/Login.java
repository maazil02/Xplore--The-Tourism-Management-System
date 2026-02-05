package travel.management.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JPanel implements ActionListener{

    JPanel p1, p2;
    public static JTextField t1;
    JPasswordField passwordField;
    JButton b1, b2, b3;
    Home home;
    JLabel l5;
    Color dg=new Color(22,59,50);
        Color peach=new Color(244,133,117);
        Color skin=new Color(254,239,233);
        Color lightb=new Color(227,239,250);
    Login() {
        
         
        setSize(1540,800);
        setBackground(skin);
        setLayout(null);
	
        p1 = new JPanel();
        p1.setBackground(lightb);
        p1.setBounds(920, 360, 360, 273);
        p1.setLayout(null);
        add(p1);
        
        
        p2 = new JPanel();
	p2.setBounds(800, 80, 600, 600);
        p2.setBackground(Color.white);
	p2.setLayout(null);
        add(p2);

	JLabel l1 = new JLabel("Username ");
	l1.setBounds(40, 20, 100, 25);
        l1.setForeground(dg);
        l1.setFont(new Font("SAN_SERIF", Font.BOLD, 15));
	p1.add(l1);

	JLabel l2 = new JLabel("Password ");
	l2.setBounds(40, 90, 100, 25);
        l2.setForeground(dg);
        l2.setFont(new Font("SAN_SERIF", Font.BOLD, 15));
	p1.add(l2);

	t1 = new JTextField();
	t1.setBounds(40, 55, 280, 25);
        t1.setBorder(BorderFactory.createEmptyBorder());
	p1.add(t1);
	
	passwordField = new JPasswordField();
	passwordField.setBounds(40, 125, 280, 25);
        passwordField.setBorder(BorderFactory.createEmptyBorder());
	p1.add(passwordField);

	
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Travel/Management/System/icons/login1.png"));
        Image i2 = i1.getImage().getScaledInstance(256, 256,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(170, -20, 256, 256);
        p2.add(l3);
        
        
        l5 = new JLabel("LOGIN");
        l5.setBounds(235, 210, 400, 50);
        l5.setFont(new Font("TIMES NEW ROMAN", Font.PLAIN, 40));
        l5.setForeground(new Color(205, 92, 92));
        l5.setBackground(Color.WHITE);
	p2.add(l5);
        
	b1 = new JButton("Login");
	b1.addActionListener(this);
        b1.setForeground(dg);
	b1.setBackground(skin);
	b1.setBounds(50, 175, 120, 25);
	p1.add(b1);
		
        b2 = new JButton("Sign Up");
	b2.addActionListener(this);
	b2.setForeground(dg);
	b2.setBackground(skin);
	b2.setBounds(190, 175, 120, 25);
        
	p1.add(b2);

	b3 = new JButton("Forgot Password");
	b3.addActionListener(this);
	b3.setForeground(dg);
	b3.setBackground(skin);
	b3.setBounds(90, 225, 170, 25);
	p1.add(b3);
      
	    
}
        public Login(Home h){
            this();
            this.home = h;
        }      
    @Override
        public void actionPerformed(ActionEvent ae){
            if(ae.getSource() == b1){
                try {
                    Conn con = new Conn();
                    String sql = "select * from account where username=? And password=?";
                    PreparedStatement st = con.c.prepareStatement(sql);

                    st.setString(1, t1.getText());
                    st.setString(2, passwordField.getText());
                    
                    ResultSet rs = st.executeQuery();
                    if (rs.next()) {
                        this.setVisible(false);
                        new CustomerHome(t1.getText()).setVisible(true);
                        home.dispose();
                     } else{
			JOptionPane.showMessageDialog(null, "Invalid Username Or Password!!!");
                    }
		} catch (Exception e2) {}
                    
            }
            if(ae.getSource() == b2){
                Signup s = new Signup();
                l5.setVisible(false);
                p1.setVisible(false);
                p2.setVisible(false);
                s.setFocusable(true);
                this.add(s);
                s.setVisible(true);
               
                
            }   
            else if(ae.getSource() == b3){
                ForgotPassword f = new ForgotPassword();
                l5.setVisible(false);
                p1.setVisible(false);
                p2.setVisible(false);
                f.setFocusable(true);
                this.add(f);
                f.setVisible(true);
            }
        }

    
 }


