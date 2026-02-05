package travel.management.system;

import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.*;        

public class HomePanel extends JPanel{
	
        JPanel homeheaderpanel;
	JLabel welcomelabel,l1,l2,l3;
        String user;
        Color dg=new Color(22,59,50);
        Color peach=new Color(244,133,117);
        Color skin=new Color(254,239,233);
        Color lightb=new Color(227,239,250);
        

	
        HomePanel() {
            
                l3 = new JLabel();
                l3.setBounds(0, 0, 1278, 714);
                
		setBorder(new EmptyBorder(0, 0, 0, 0));
		setBackground(skin);
		this.setSize(1278, 900);
		setLayout(null);
		

		homeheaderpanel = new JPanel();
		homeheaderpanel.setBorder(new EmptyBorder(0, 0, 0, 0));
		homeheaderpanel.setBackground(dg);
		homeheaderpanel.setLayout(null);
		homeheaderpanel.setBounds(7, 7, 1278, 63);
		add(homeheaderpanel);
                
                JLabel lblHome = new JLabel("Home Page");
		lblHome.setForeground(lightb);
                lblHome.setHorizontalAlignment(SwingConstants.LEFT);
		lblHome.setFont(new Font("Segoe UI", Font.BOLD, 29));
		lblHome.setBounds(5, 8, 380, 45);
		homeheaderpanel.add(lblHome);

                ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Travel/Management/System/icons/frontpage.gif"));
                Image i2 = i1.getImage().getScaledInstance(1173, 564, Image.SCALE_DEFAULT);
                ImageIcon i3 = new ImageIcon(i2);
                l1 = new JLabel(i3);
                l1.setBounds(0, 150, 1278, 714);
                add(l1); 
//                for(int i=0; i<=5; i++){
//                    this.image[i] = new ImageIcon(ClassLoader.getSystemResource("Travel/Management/System/icons/h1.jpg"));
//                    this.jimage[i] = this.image[i].getImage().getScaledInstance(1053, 750,Image.SCALE_DEFAULT);
//                    this.iimage[i] = new ImageIcon(this.jimage[i]); 
//                    this.jlabel[i] = new JLabel(this.iimage[i]);
//                    this.jlabel[i].setBounds(660, 0, 880, 750);
//                    add(this.jlabel[i]);
//                }
		welcomelabel = new JLabel("Welcome");
		welcomelabel.setHorizontalAlignment(SwingConstants.CENTER);
		welcomelabel.setFont(new Font("Segoe UI", Font.BOLD, 40));
		welcomelabel.setForeground(dg);
		welcomelabel.setBounds(0, 90, 1278, 50);
		add(welcomelabel);
                
                l2 = new JLabel();
		l2.setHorizontalAlignment(SwingConstants.CENTER);
		l2.setFont(new Font("Segoe UI", Font.BOLD, 35));
		l2.setForeground(Color.BLUE);
		l2.setBounds(0, -35, 1278, 50);
		l1.add(l2);
}	

	public HomePanel(AdminHome a){
		this();
                welcomelabel.setText("Welcome Administrator");
	}

	public HomePanel(CustomerHome c, String user) {
		this();
                this.user = user;
                try{
                    Conn conn = new Conn();
                    PreparedStatement ps = conn.c.prepareStatement("select *from account where username='"+user+"'");
                    ResultSet rs = ps.executeQuery();
                    if(rs.next()){
                        welcomelabel.setText("Welcome "+rs.getString("name"));
                    }
        }catch(Exception e){}
                
	}
        
        
}