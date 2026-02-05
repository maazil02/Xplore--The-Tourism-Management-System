package travel.management.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.border.*;
import net.proteanit.sql.DbUtils;

public class PackagePanel extends JPanel implements ActionListener{
    
    JPanel panel;
    JLabel l1;
    JButton b1, b2, b3,b4;
    JTable table;
    String place, user;
    JScrollPane tableviewscroll;
    public PackageDetails pd;
    public CustomerHome c;
    public AdminHome a;
    Color dg=new Color(22,59,50);
        Color peach=new Color(244,133,117);
        Color skin=new Color(254,239,233);
        Color lightb=new Color(227,239,250);
    
    public PackagePanel(AdminHome a){
        this();
        this.a = a;
    }
    public PackagePanel(CustomerHome c, String user){
        this();
        this.c = c;
        this.user = user;
        b1.setVisible(false);
        b4.setVisible(false);
    }
    
    PackagePanel(){
    
                setBorder(new EmptyBorder(0, 0, 0, 0));
		setBackground(skin);
		this.setSize(1278, 900);
		setLayout(null); 
        
                panel = new JPanel();
		panel.setBackground(dg);
		panel.setBounds(7, 7, 1278, 160);
		add(panel);
		panel.setLayout(null);
		
		l1 = new JLabel("All Packages");
		l1.setIcon(null);
		l1.setBounds(5, 55, 224, 45);
		panel.add(l1);
		l1.setBackground(dg);
		l1.setForeground(lightb);
		l1.setFont(new Font("Segoe UI", Font.BOLD, 30));
                
                b1 = new JButton("Add Package");
		b1.setBorder(new EmptyBorder(0, 0, 0, 0));
		b1.setBounds(1110, 120, 140, 30);
		panel.add(b1);
                b1.addActionListener(this);
		b1.setCursor(new Cursor(Cursor.HAND_CURSOR));
		b1.setFocusable(false);
		b1.setForeground(lightb);
		b1.setFont(new Font("Segoe UI", Font.BOLD, 15));
		b1.setBackground(dg);
                
                b4 = new JButton("Delete Package");
		b4.setBorder(new EmptyBorder(0, 0, 0, 0));
		b4.setBounds(950, 120, 140, 30);
		panel.add(b4);
                b4.addActionListener(this);
		b4.setCursor(new Cursor(Cursor.HAND_CURSOR));
		b4.setFocusable(false);
		b4.setForeground(lightb);
		b4.setFont(new Font("Segoe UI", Font.BOLD, 15));
		b4.setBackground(dg);
                
                tableviewscroll = new JScrollPane();
		tableviewscroll.setBorder(new EmptyBorder(0, 0, 0, 0));
		tableviewscroll.setBounds(7, 172, 1271, 617);
		for(Component c : tableviewscroll.getComponents())
		{
			c.setBackground(lightb);
		}
		add(tableviewscroll);
                  
                table = new JTable();
		table.setBorder(new LineBorder(Color.LIGHT_GRAY));
		table.getTableHeader().setBackground(dg);
		table.getTableHeader().setForeground(lightb);
		table.setSelectionBackground(new Color(240, 255, 255));
		table.getTableHeader().setFont(new Font("Arial",Font.BOLD,20));
		table.setFont(new Font("Segoe UI",Font.PLAIN,20));
		table.getTableHeader().setPreferredSize(new Dimension(50,40));
		table.setFocusable(false);
		table.setDragEnabled(false);
		table.setRowHeight(40);
		createtablemodel();
                table.setDefaultEditor(Object.class, null);
		table.setCursor(new Cursor(Cursor.HAND_CURSOR));
		table.setGridColor(peach);
		table.getTableHeader().setReorderingAllowed(false);
                tableviewscroll.setViewportView(table);
		table.addMouseListener(new MouseAdapter()
		{
			public void mousePressed(MouseEvent e)
			{
			    if(e.getClickCount()>1 && e.getButton()==MouseEvent.BUTTON1){
				JTable t = (JTable) e.getSource();
				int row = t.getSelectedRow();
				place = table.getValueAt(row, 0)+"";
                                panel.setVisible(false);
                                tableviewscroll.setVisible(false);
                                if(a != null){
				pd = new PackageDetails(a, place);
                                add(pd);
                                pd.setVisible(true);
                                }
                                if(c != null){
				pd = new PackageDetails(c, place, user);
                                add(pd);
                                pd.setVisible(true);
                                }
                            }
                        }
                });
    }
    public void actionPerformed(ActionEvent ae){
            if(ae.getSource() == b1){
                new AddPackage(this).setVisible(true);
            }
            
            if(ae.getSource() == b4){
                new DeletePackage(this).setVisible(true);
            }
    }
    
    public void createtablemodel()
	{
            try{
                 Conn conn = new Conn();
                 String sql = "select place as 'Place Name',state as 'City/State Name',price as 'Price',days_nights as 'Days And Nights' from package" ;
                 PreparedStatement ps = conn.c.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery();
		 if(rs!=null){
			table.setModel(DbUtils.resultSetToTableModel(rs));
                 }
		 table.getColumnModel().getColumn(0).setMaxWidth(300);
		 table.getColumnModel().getColumn(1).setMaxWidth(300);
                 table.getColumnModel().getColumn(2).setMaxWidth(300);
                 table.getColumnModel().getColumn(3).setMaxWidth(371);
            } catch(Exception ae){}
        
        }
}
