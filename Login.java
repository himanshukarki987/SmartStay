package hostel_pg;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.*;

public class Login extends JFrame implements ActionListener 
{
	JLabel title;
    JLabel  UserName, Password,non;
    

    JTextField txtuser,txtpassword;

    JRadioButton Tenent, hostel;
    ButtonGroup bg1;
    JButton Login,Reset,click;
    module ob;
    
    
    public Login()
    {
    	this.getContentPane().setBackground(new Color(255,228,225));
        setTitle("TENENT LOGIN Form");
        setSize(500, 400);
        setLayout(null);

      
        title = new JLabel("TENENT LOGIN  FORM");
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setBounds(130, 20, 350, 40);
        add(title);
        
        UserName=new JLabel("USER NAME:");
        UserName.setBounds(40,100,100,30);
        add(UserName);
        txtuser =new JTextField();
        txtuser.setBounds(120,100,200,30);
        add(txtuser);
         
        

       
        Password=new JLabel("Password:");
        Password.setBounds(40, 140, 100, 30);
        add(Password);
        txtpassword = new JTextField();
        txtpassword.setBounds(120, 140, 200, 30);
        add(txtpassword);
       
        
       

        Tenent=new JRadioButton("Tenent");
        Tenent.setBounds(120, 60, 80, 30);
        add(Tenent);

        hostel=new JRadioButton("hostel");
        hostel.setBounds(250, 60, 150, 30);
        add(hostel);
        
        bg1=new ButtonGroup();
        bg1.add(Tenent);
        bg1.add(hostel);
       
        
        Login=new JButton("Login");
        Login.setBounds(140, 190, 80, 30);
        
        Login.addActionListener(this);
        add(Login);
        
        Reset=new JButton("Reset");
        Reset.setBounds(250,190,80,30);
        add(Reset);
        
        
        Reset.addActionListener(this);
        
        non=new JLabel("If Not Registered");
        non.setFont(new Font("Times New Roman", Font.BOLD, 26));
        non.setBounds(40,220,200,40);
        add(non);
        
        click=new JButton("Click Here");
        click.setBounds(200, 260, 100, 40);
        
        click.addActionListener(this);
        add(click);
        
        
        
        
        setVisible(true);
    }
   

    @Override
	public void actionPerformed(ActionEvent e) 
	{
    	if(e.getSource()==click)
    	{
	    	if (Tenent.isSelected())
	    		new Registration();
	    	else if(hostel.isSelected())
	    		new hostel_Reg();
	    	else 
	    		JOptionPane.showMessageDialog(this,"Select Tenent/Hostel First ","Warning", JOptionPane.OK_OPTION);
    		
    	}
    	if(e.getSource()==Login)
    	{
    		String s1= txtuser.getText().trim();
    		String s2= txtpassword.getText().trim();
    		
    		if(s1.equals(""))
    		{
    			System.out.println("Please Enter the valid username");
    			return;
    		}
    		if(s2.equals(""))
    		{
    			System.out.println("Please Enter the valid password");
    			return;
    		}
    	
    		String query1="select * from user_hostel where user_name='"+txtuser.getText().trim()+ "' and password='"+txtpassword.getText().trim()+"'";
    		System.out.println(query1);
    		
    		String query2="select * from user_tenent where user_name='"+txtuser.getText().trim()+ "' and password='"+txtpassword.getText().trim()+"'";
    		System.out.println(query2);
    		
    		
    		if(hostel.isSelected() && validateUser(query1))
    			new hostel_dashboard(s1);
    		else if(Tenent.isSelected() && validateUser(query2))  
    			new tenant_dashboard(s1);
    		else 
    			JOptionPane.showMessageDialog(this,"Username or Password is Wrong ","Warning", JOptionPane.OK_OPTION);
    		

   		}
    		
	}
    
    boolean validateUser(String query)
    {
    	boolean b=false;
		try
    	{
    			Class.forName("com.mysql.cj.jdbc.Driver");
    			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg","root","12345678");
    			Statement ps=con.createStatement();
    			ResultSet rs=ps.executeQuery(query);
    			if(rs.next())
    				b=true;
    				
    			con.close();
    			ps.close();
    	}
    	catch(Exception w1) 
    	{
    		System.out.print(w1);
    	}

    	return b;
    }
    		
    
    void modify(String query)
    {
    	try
    	{
    			Class.forName("com.mysql.cj.jdbc.Driver");
    			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg","root","12345678");
    			System.out.println("Databas connected ");
    			Statement ps=con.createStatement();
    			ps.executeUpdate(query);
    			System.out.println("Operation SuccessFull ");
    			con.close();
    			ps.close();
    	}
    	catch(Exception e) 
    	{
    		System.out.print(e);
    	}
    	
    }
	public static void main(String[] args)
	{
		new Login();
	}
		// TODO Auto-generated method stub

}

