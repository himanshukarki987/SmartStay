package hostel_pg;

import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;



public class user_personal extends JFrame implements ActionListener , ItemListener
{
	JLabel title;
    JLabel  HName, HMobile ,User_id,Password,ConPassword;
    JTextField txtname,txtMobile,txtpassword,txtuser,txtConPass;

    JRadioButton Tenent, hostel;
    ButtonGroup bg1;
    JButton Submit,Reset,Search;
    Connection conn=null;
    Statement stt=null;
    ResultSet rs=null;
	private Object String;
	  module ob;
    
    public user_personal()
    {
    	this.getContentPane().setBackground(new Color(230,230,250));
        setTitle("LOGIN FORM");
        setSize(500, 500);
        setLayout(null);

      
        title = new JLabel("Create User & Personal");
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setBounds(120, 10, 300, 40);
        add(title);
        
        Tenent=new JRadioButton("Tenent");
        Tenent.setBounds(120, 60, 80, 30);
        add(Tenent);

        hostel=new JRadioButton("hostel");
        hostel.setBounds(250, 60, 150, 30);
        add(hostel);
        
        bg1=new ButtonGroup();
        bg1.add(Tenent);
        bg1.add(hostel);
       
        
        Tenent.addItemListener(this);
        hostel.addItemListener(this);
        
        HName=new JLabel("Enter Hostel NAME:");
        HName.setBounds(40,100,200,30);
        add(HName);
        txtname =new JTextField();
        txtname.setBounds(190,100,200,30);
        add(txtname);
        
       
        HMobile=new JLabel("Enter the Mobile NO:");
        HMobile.setBounds(40, 140, 200, 30);
        add(HMobile);
        txtMobile = new JTextField();
        txtMobile.setBounds(190, 140, 200, 30);
        add(txtMobile);
       
        Search=new JButton("Search");
        Search.setBounds(220, 170, 80, 30);
        
        Search.addActionListener(this);
        add(Search);
       
        
        User_id=new JLabel("Your User ID:");
        User_id.setBounds(40, 200, 200, 30);
        add(User_id);
        txtuser = new JTextField();
        txtuser.setBounds(190, 200, 200, 30);
        add(txtuser);
        
        Password=new JLabel("Create Password:");
        Password.setBounds(40, 240, 200, 30);
        add(Password);
        txtpassword = new JTextField();
        txtpassword.setBounds(190, 240, 200, 30);
        add(txtpassword);
        
        ConPassword=new JLabel("Confurm Password:");
        ConPassword.setBounds(40, 280, 200, 30);
        add(ConPassword);
        txtConPass = new JTextField();
        txtConPass.setBounds(190, 280, 200, 30);
        add(txtConPass);

              
        
        Submit=new JButton("Submit");
        Submit.setBounds(140, 350, 90, 30);
        
        Submit.addActionListener(this);
        add(Submit);
        
        Reset=new JButton("Reset");
        Reset.setBounds(250,350,90,30);
        add(Reset);
        Reset.addActionListener(this);
        
        setVisible(true);
} 
    
    void searchData()
	{
    	String  Hname= txtname.getText().trim();
		String  Hmobile=  txtMobile.getText().trim();
		
		String query = "SELECT h.hostel_id, ho.mobile FROM hostel h JOIN hostel_owner ho ON h.hostel_id = ho.hostel_id WHERE h.hostel_name='"+Hname+"' AND ho.mobile ='"+Hmobile+"'";
		System.out.println(query);
		
		String username=Hname;
		
		if(Hname.indexOf(" ")!=-1)
		 username=Hname.substring(0,Hname.indexOf(" "));
		
		
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg","root","12345678");
			//System.out.println("Database connected ");
			stt=conn.createStatement();
			rs=stt.executeQuery(query);
			while(rs.next())
			{
				username+="_"+rs.getString("h.hostel_id");
			}
			conn.close();
			stt.close();
			rs=null;
		}
		catch(Exception e) 
		{
			System.out.print(e);
		}
		
		txtuser.setText(username);
	}
    
    void SearchTenetdata()
   	{
       	String  Hname= txtname.getText().trim();
   		String  Hmobile=  txtMobile.getText().trim();
   		
   		String query1 ="SELECT id,name FROM tenant WHERE name='" + Hname + "' AND mobile='" + Hmobile + "'";

   		System.out.println(query1);
   		
   		String user=Hname;
   		
   		if(Hname.indexOf(" ")!=-1)
   			user=Hname.substring(0,Hname.indexOf(" "));
   		
   		
   		try
   		{
   			Class.forName("com.mysql.cj.jdbc.Driver");
   			conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg","root","12345678");
   			//System.out.println("Database connected ");
   			stt=conn.createStatement();
   			rs=stt.executeQuery(query1);
   			while(rs.next())
   			{
   				user+="_"+rs.getString("id");
   			}
   			conn.close();
   			stt.close();
   			rs=null;
   		}
   		catch(Exception e) 
   		{
   			System.out.print(e);
   		}
   		
   		txtuser.setText(user);
   	}
    
    void HostelUserDetail()
    {
    	String user= txtuser.getText().trim();
    	String Passwords= txtpassword.getText().trim();
    	//String Cpass= txtConPass.getText().trim();
    	String hid=user.substring(user.indexOf("_")); 
    	
    	String q1="Insert into user_hostel (user_name,password,Hostel_id) VALUES ('"+user+"','"+Passwords+"',"+hid+")";
    	System.out.println(q1);
    	
    }
   void TenentUserDetalis()
   {
   		String user= txtuser.getText().trim();
   		String Passwords= txtpassword.getText().trim();
   	//String Cpass= txtConPass.getText().trim();
   		String hid=user.substring(user.indexOf("_")); 
   	
   		String q2="Insert into user_Tenent (user_name,password, tenant_id) VALUES ('"+user+"','"+Passwords+"',"+hid+")";
   		System.out.println(q2);
   }
    
    @Override
    public void itemStateChanged(ItemEvent e)
    {
    	if (Tenent.isSelected())
    	    HName.setText("Enter Tenant Name:");
    	else
    	    HName.setText("Enter Hostel Name:");
    }

	
	@Override
	public void actionPerformed(ActionEvent e) 
	{
		
		if(e.getSource()==Search)
		{
			if(hostel.isSelected())
				searchData();
			else if(Tenent.isSelected())
				SearchTenetdata();
					
			
		}
		if(e.getSource()==Submit)
		{
			
        	String user= txtuser.getText().trim();
        	String Passwords= txtpassword.getText().trim();
        	String hid=user.substring(user.indexOf("_")+1); 
			String query="";
			System.out.print(query);
			
			if(hostel.isSelected())
			{
				query="INSERT INTO user_hostel( user_name ,password ,Hostel_id ) VALUES ('" + user + "','" + Passwords + "','" + hid + "')";
				System.out.println(query);
				System.out.print(query);
				ob=new module();
				ob.modify(query);
			}
			if(Tenent.isSelected())
			{
				query="INSERT INTO  user_Tenent(user_name ,password ,tenant_id) VALUES ('" + user + "','" + Passwords + "','" + hid + "')";
				System.out.println(query);
				ob=new module();
				ob.modify(query);
			}
		}
	}
	

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		new user_personal();
	}

}
