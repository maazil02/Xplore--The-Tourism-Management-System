package travel.management.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Home extends JFrame implements ActionListener{
    
    public Login l;
    public AdminLogin a;
        Color dg=new Color(22,59,50);
        Color peach=new Color(244,133,117);
        Color skin=new Color(254,239,233);
        Color lightb=new Color(227,239,250);
    
    ImageIcon i1 = null, i2 = null, i3 = null, i4 = null, i5 = null, i6 = null;
    ImageIcon[] image = new ImageIcon[]{i1, i2, i3, i4, i5, i6};
    
    ImageIcon i7 = null, i8 = null, i9 = null, i10 = null, i20 = null, i21 = null;
    ImageIcon[] image1 = new ImageIcon[]{i7,i8,i9,i10,i20,i21};
    
    Image j1 = null, j2 = null, j3 = null, j4 = null, j5 = null, j6 = null;
    Image[] jimage = new Image[]{j1, j2, j3, j4, j5, j6};
    
    ImageIcon i11 = null, i12 = null, i13 = null, i14 = null, i15 = null, i16 = null;
    ImageIcon[] iimage = new ImageIcon[]{i11, i12, i13, i14, i15, i16};
    
    JLabel l1, l2, l3, l4, l5, l6, l7, l8,l61;
    JLabel[] jlabel = new JLabel[]{l1, l2, l3, l6, l7, l8,l61};
    
    JButton b1, b2, b3, btn;
    JPanel contentPane, button,button1, panel1;
    
    public static void main(String[] args) {
        new Home().setVisible(true);
        
    }
    
    Home() {
        
        super("Xplore- The Tourism Management System");
        
        
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        contentPane = new JPanel();
        contentPane.setBackground(Color.WHITE);
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        button = new JPanel();
        button.setBackground(dg);
        button.setBounds(660, 0, 880, 60);
        button.setLayout(null);
        contentPane.add(button);
        
        button1 = new JPanel();
        button1.setBackground(dg);
        button1.setBounds(0, 0, 660, 810);
        button1.setLayout(null);
        contentPane.add(button1);
        
        
        panel1 = new JPanel();
        panel1.setBackground(lightb);
        panel1.setBounds(0, 60, 1540, 750);
        panel1.setLayout(null);
        contentPane.add(panel1);
        
        i4 = new ImageIcon(ClassLoader.getSystemResource("Travel/Management/System/icons/xplore.png"));
        Image i5 = i4.getImage().getScaledInstance(496, 425, Image.SCALE_DEFAULT);
        i6 = new ImageIcon(i5); 
        l4 = new JLabel(i6);
        l4.setBounds(60, 10, 496, 425);
	button1.add(l4);
        
        i10 = new ImageIcon(ClassLoader.getSystemResource("Travel/Management/System/icons/xplore2.png"));
        Image i20 = i10.getImage().getScaledInstance(525, 95, Image.SCALE_DEFAULT);
        i21 = new ImageIcon(i20); 
        l5 = new JLabel(i21);
        l5.setBounds(60, 550, 525, 95);
	button1.add(l5);
        
        
        b1 = new JButton("Home");
        b1.setForeground(dg);
	b1.setBackground(lightb);
        b1.setBounds(317, 7, 100, 46);
        b1.addActionListener(this);
        b1.setFocusable(false);
        button.add(b1);
        btn = b1;
        activeButton(b1);
        
       
        b2 = new JButton("Login");
        b2.setForeground(dg);
        b2.setBackground(lightb);
	b2.setBounds(417, 7, 100, 46);
        b2.addActionListener(this);
        b2.setFocusable(false);
        button.add(b2);
        
        b3 = new JButton("Admin");
        b3.setForeground(dg);
	b3.setBackground(lightb);
        b3.setBounds(517, 7, 100, 46);
        b3.addActionListener(this);
        b3.setFocusable(false);
        button.add(b3);
        
        //this.setVisible(true);
        panel1.setVisible(true);
        
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Travel/Management/System/icons/home1.gif"));
        Image i2 = i1.getImage().getScaledInstance(800, 550,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2); 
	JLabel l3 = new JLabel(i3);
        l3.setBounds(660, 70, 880, 750);
	panel1.add(l3);
        
        
        JLabel l6 = new JLabel("WELCOME");
        l6.setForeground(dg);
        l6.setFont(new Font("Bradley Hand ITC", Font.BOLD, 80));
        l6.setBounds(910, -40, 1500, 200);
	panel1.add(l6);
        
        
        JLabel l61 = new JLabel("Travelista");
        l61.setForeground(dg);
        l61.setFont(new Font("Bradley Hand ITC", Font.BOLD, 55));
        l61.setBounds(980, 25, 1500, 200);
	panel1.add(l61);
    }
    
    @Override
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == b1){
             activeButton(b1);
             panel1.setVisible(true);
             
        }
        if(ae.getSource() == b2){
             activeButton(b2);
             l = new Login(this);
             l.setFocusable(true);
             l.setLocation(0,60);
             l.setVisible(true);
             contentPane.add(l);
             Login.t1.requestFocus();
             
             
        }
        if(ae.getSource() == b3){
             activeButton(b3);
             a = new AdminLogin(this);
             a.setFocusable(true);
             a.setLocation(0,60);
             a.setVisible(true);
             contentPane.add(a);
             AdminLogin.t1.requestFocus();
             }    
          

    }
    public void activeButton(JButton b){
       // btn.setForeground(Color.WHITE);
        btn.setBackground(lightb);        //after pressing button color
        btn = b;
        btn.setForeground(dg);        //font of button(inside)
        btn.setBackground(lightb);         //pressed button
        disable();
    }
    @Override
    public void disable(){
       if (panel1!=null && panel1.isVisible()){
            panel1.setVisible(false);
        } 
        else if (l!=null && l.isVisible()){
            l.setVisible(false);
        }
        else if(a!=null && a.isVisible()){
            a.setVisible(false);
      }
    }
}
  
       
        
        
    

    