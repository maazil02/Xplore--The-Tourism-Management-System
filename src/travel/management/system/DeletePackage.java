/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package travel.management.system;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.event.*;
import java.io.*;
import javax.imageio.ImageIO;
import java.sql.*;

public class DeletePackage extends JFrame implements ActionListener{

    JPanel headerpanel;
    JTextField t1, t2, t3, t4;
    JTextArea ta1;
    JLabel l1, l2, l3;
    JButton b1, b2, b3;
    PackagePanel pp;
    PackageDetails pd;
    String place;
        Color dg=new Color(22,59,50);
        Color peach=new Color(244,133,117);
        Color skin=new Color(254,239,233);
        Color lightb=new Color(227,239,250);
    
    DeletePackage(){
        
                setSize(750, 650);
                setLocationRelativeTo(null);
                getContentPane().setBackground(Color.WHITE);
                setLayout(null);
                
                headerpanel = new JPanel();
                headerpanel.setBackground(dg);
		headerpanel.setBounds(0, 0, 750, 50);
		add(headerpanel);
                headerpanel.setLayout(null);

                
                l1 = new JLabel("Delete Package");
		l1.setForeground(lightb);
		l1.setFont(new Font("Segoe UI Emoji", Font.BOLD, 30));
                l1.setHorizontalAlignment(SwingConstants.CENTER);
                l1.setBounds(0, 2, 750, 50);
		headerpanel.add(l1);
                   
                l2 = new JLabel("Enter Place name to Delete");
                l2.setForeground(dg);
		l2.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
		l2.setBounds(30, 290, 250, 40);
		add(l2);     
                
                t1 = new JTextField();
		t1.setForeground(Color.DARK_GRAY);
		t1.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
		t1.setBounds(350, 290, 240, 40);
		add(t1);
                
                
                b1 = new JButton("Delete");
		b1.addActionListener(this);
		b1.setFocusable(false);
                b1.setForeground(lightb);
		b1.setBackground(dg);
		b1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		b1.setBounds(290, 465, 110, 30);
		b1.setCursor(new Cursor(Cursor.HAND_CURSOR));
		add(b1);
    } 
    
    public DeletePackage(PackagePanel pp){
               this();
               this.pp=pp;
   } 
    
    
 
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1){
            try {
                place=t1.getText();
                 Conn conn = new Conn();
                 String sql = "delete from package where place='"+place+"'";
                 String sql1 = "Select * from package";
                 PreparedStatement ps = conn.c.prepareStatement(sql);
                 PreparedStatement ps1 = conn.c.prepareStatement(sql1);
                 ResultSet rs = ps1.executeQuery();
                 if(rs.next()){
                 ps.executeUpdate();
                 JOptionPane.showMessageDialog(null, "Package Deleted Successfully");
                 pp.createtablemodel();
                 this.dispose();}
                 else{
                     JOptionPane.showMessageDialog(null, "UnderFlow");
                 } 
        }catch(Exception ae){
            
        }
    }
}
}
