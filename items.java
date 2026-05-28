package hostel_pg;

import java.awt.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.swing.*;


public class items extends JFrame {
    
    private JPanel parent,jp1,jp2,jp3,jp4,jp5,jp6,jp9,jp10;
    private JLabel l1, Food, Renttype, city, price, hostel,hostelname,Id,l5,Wid;
    private JLabel l2,roomid,Hostel,DIn,Dout,City,tenent,Status;
    private JLabel l3,ID,Name,Rent,typ,loc,bal,rt;
    private JButton Book,Save,Remove;
    private JButton Decline,Aprov;
    private JPanel jp7,jp8;
    private JLabel l4,ID1,Name1,Rent1,typ1,loc1,bal1,rt1,ID2;
 

    JPanel getitem(String hname,String food,String Price,String City,String rent_type,String Rname,String id,String s1) {
    	
    	//String selectedRoomId;
    	
    	System.out.print(hname+" - > "+s1);
    	System.out.print(hname+" - > "+id);
    	
    	parent=new JPanel();
    	parent.setLayout(new GridLayout(2,0,10,10)); 
      
        jp1 = new JPanel();
        jp1.setBackground(null);
        jp1.setLayout(new FlowLayout(FlowLayout.CENTER));
        
        
        jp2 = new JPanel(new GridLayout(9,0));
        
        ImageIcon ic = new ImageIcon(getClass().getResource("unnamed.png"));
        Image img = ic.getImage();
        Image scaledImg = img.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        ic = new ImageIcon(scaledImg);
        l1 = new JLabel(ic);
        l1.setFont(new Font("Times New Roman", Font.BOLD, 20));
        
        jp1.add(l1);
        
        parent.add(jp1);
        parent.add(jp2);
        
        hostel = new JLabel("Hostel name : "+hname);
        jp2.add(hostel);
        
        Food = new JLabel("Food : "+food);
        
        jp2.add(Food);
        
        Renttype = new JLabel("RentType : "+rent_type);
        jp2.add(Renttype);
        
        city = new JLabel("City : "+City);
        jp2.add(city);
        
        hostelname = new JLabel("roomname :"+Rname);
        jp2.add(hostelname);
        
        
        Id = new JLabel("ID :"+id) ;
        jp2.add(Id);
  

        price = new JLabel("Price : "+Price);
        jp2.add(price);
        
        Book=new JButton("BOOK NOW");
        Book.addActionListener(e -> {
        		 new Stay(id,s1);   
        });

        jp2.add(Book);
        
        Save = new JButton(" ❤️Save Rooms");

        Save.addActionListener(e -> {
        	String Query="";
        	Query="select * from wishlist  where room_id='"+id+"' and username ='"+s1+"'";
    	    System.out.println(Query);
    	    if(isRoomSaved(Query))
    	    {
    	    	JOptionPane.showConfirmDialog(this,"This Record Already Exist, Update for Change","Confirm",JOptionPane.OK_CANCEL_OPTION);
    	    	return;
    	    }
        	
        	
        	String query = "INSERT INTO wishlist(room_id, tenant_id, username) VALUES("
        			 + id + "," + s1.substring(s1.indexOf('_') + 1) + ",'" + s1 + "')";
        	
        	System.out.println(query);
        	module ob=new module();
    		ob.modify(query);
    		

        });

        jp2.add(Save);
        return parent;
        
        
    }
   

    JPanel getStays(String id,String hostel_name,String dateIn,String dateout,String city_name,String tenent_user,String status) {
    	
    	//String selectedRoomId;
    	parent=new JPanel();
    	parent.setLayout(new GridLayout(2,0,10,10)); 
      
        jp3 = new JPanel();
        jp3.setBackground(null);
        jp3.setLayout(new FlowLayout(FlowLayout.CENTER));
        
        
        jp4 = new JPanel(new GridLayout(8,0));
        
        ImageIcon ic = new ImageIcon(getClass().getResource("unnamed.png"));
        Image img = ic.getImage();
        Image scaledImg = img.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        ic = new ImageIcon(scaledImg);
        l2 = new JLabel(ic);
        l2.setFont(new Font("Times New Roman", Font.BOLD, 20));
        
        jp3.add(l2);
        
        parent.add(jp3);
        parent.add(jp4);
        
        roomid = new JLabel("ID : "+id);
        jp4.add(roomid);
        
        Hostel = new JLabel("Hostel name : "+hostel_name);
        
        jp4.add(Hostel);
        
        DIn = new JLabel("DateIN : "+dateIn);
        jp4.add(DIn);
        
        Dout = new JLabel("DateOut : "+dateout);
        jp4.add(Dout);
        
        City = new JLabel("City :"+city_name);
        jp4.add(City);
       
        tenent = new JLabel("tenent_user :"+tenent_user) ;
        jp4.add(tenent);
        
        Status=new JLabel("Status :"+status);
        jp4.add(Status);
  
        return parent;
    }
    
    JPanel getTotalRooms(String id,String name,String rent,String type,String locat,String balcony,String Rent_type)
    {
    	parent=new JPanel();
    	parent.setLayout(new GridLayout(2,0,10,10));
    	jp6 = new JPanel();
        jp6.setBackground(null);
        jp6.setLayout(new FlowLayout(FlowLayout.CENTER));
    	
    	 
         
         jp5=new JPanel(new GridLayout(8,0));
         
         ImageIcon ic = new ImageIcon(getClass().getResource("hostel.png"));
         Image img = ic.getImage();
         Image scaledImg = img.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
         ic = new ImageIcon(scaledImg);
         l3 = new JLabel(ic);
         l3.setFont(new Font("Times New Roman", Font.BOLD, 20));
         
         jp6.add(l3);
         parent.add(jp6);
         parent.add(jp5);
         
    	ID = new  JLabel("roomID :"+id);
    	jp5.add(ID);
    	
    	Name=new JLabel("roomName :"+name);
    	jp5.add(Name);
    	Rent=new JLabel("Rent :"+rent);
    	jp5.add(Rent) ;
    	typ=new JLabel("RoomType :"+type);
    	jp5.add(typ);
    	loc=new JLabel("Location :"+locat);
    	jp5.add(loc);
    	bal=new JLabel("balcony :"+balcony);
    	jp5.add(bal);
    	rt=new JLabel("rent Type :"+Rent_type);
    	jp5.add(rt);
    	
    	return parent;
    }

    JPanel getRequest(String room_id,String id,String name,String rent,String type,String locat,String balcony,String Rent_type,String Status)
    {
    	parent=new JPanel();
    	parent.setLayout(new GridLayout(2,0,10,10));
    	jp7 = new JPanel();
        jp7.setBackground(null);
        jp7.setLayout(new FlowLayout(FlowLayout.CENTER));
    	
    	 
         
         jp8=new JPanel(new GridLayout(10,0));
         
         ImageIcon ic = new ImageIcon(getClass().getResource("hostel.png"));
         Image img = ic.getImage();
         Image scaledImg = img.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
         ic = new ImageIcon(scaledImg);
         l4 = new JLabel(ic);
         l4.setFont(new Font("Times New Roman", Font.BOLD, 20));
         
         jp7.add(l4);
         parent.add(jp7);
         parent.add(jp8);
         
    	ID1 = new  JLabel("roomID :"+room_id);
    	jp8.add(ID1);
    	ID2 = new JLabel("ID:"+id+" Status "+Status);
    	jp8.add(ID2);
    	Name1=new JLabel("room_Name :"+name);
    	jp8.add(Name1);
    	Rent1=new JLabel("Rent :"+rent);
    	jp8.add(Rent1) ;
    	typ1=new JLabel("Room_Type :"+type);
    	jp8.add(typ1);
    	loc1=new JLabel("Location :"+locat);
    	jp8.add(loc1);
    	bal1=new JLabel("balcony :"+balcony);
    	jp8.add(bal1);
    	rt1=new JLabel("rent_Type :"+Rent_type);
    	jp8.add(rt1);
    	
    	
    	Aprov=new JButton("👍️ Request approv");
    	Aprov.addActionListener(e -> {
    		String query = "UPDATE booking_info SET status='Approved' WHERE id="+id;
    		System.out.print(query);
    		module ob=new module();
    		ob.modify(query);
    	});
        jp8.add(Aprov);
        Decline=new JButton("💁 Request Decline");
        Decline.addActionListener(e-> {
        	String query = "UPDATE booking_info SET status='Decline' WHERE id="+id;
    		System.out.print(query);
    		module ob=new module();
    		ob.modify(query);
        	
        	
        });
        jp8.add(Decline);
        
        
        if(Status.equals("Decline") || Status.equals("Approved"))
        {
        	Aprov.setVisible(false);
        	Decline.setVisible(false);
        }
        
    	return parent;
    }
//    void wishlist(JPanel jp9 , String sql)
//    {
//    	
//    }
    
JPanel getSaved(String hname,String food,String Price,String City,String rent_type,String Rname,String id,String s1,String wid) {
    	
    	
    	parent=new JPanel();
    	parent.setLayout(new GridLayout(2,0,10,10)); 
      
        jp10 = new JPanel();
        jp10.setBackground(null);
        jp10.setLayout(new FlowLayout(FlowLayout.CENTER));
        
        
        jp9 = new JPanel(new GridLayout(9,0));
        
        ImageIcon ic = new ImageIcon(getClass().getResource("unnamed.png"));
        Image img = ic.getImage();
        Image scaledImg = img.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        ic = new ImageIcon(scaledImg);
        l5 = new JLabel(ic);
        l5.setFont(new Font("Times New Roman", Font.BOLD, 20));
        
        jp10.add(l5);
        
        parent.add(jp10);
        parent.add(jp9);
        
        hostel = new JLabel("Hostel name : "+hname);
        jp9.add(hostel);
        
        Food = new JLabel("Food : "+food);
        
        jp9.add(Food);
        
        Renttype = new JLabel("RentType : "+rent_type);
        jp9.add(Renttype);
        
        city = new JLabel("City : "+City);
        jp9.add(city);
        
        hostelname = new JLabel("roomname :"+Rname);
        jp9.add(hostelname);
        
        Id = new JLabel("ID :"+id) ;
        jp9.add(Id);
        
        price = new JLabel("Price : "+Price);
        jp9.add(price);
        
        Wid=new JLabel("wid :"+wid);
        jp9.add(Wid);
        
        Remove=new JButton(" Remove from wishlist");
    	Remove.addActionListener(e -> {
    		String query = "DELETE FROM  wishlist WHERE w_id="+wid;
    		System.out.print(query);
    		module ob=new module();
    		ob.modify(query);
    	});
        jp9.add(Remove);
        
        return parent;
        
        
    }


    
    boolean isRoomSaved(String Query) 
    {
    	try
    	{
    			Class.forName("com.mysql.cj.jdbc.Driver");
    			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg","root","12345678");
    			System.out.println("Databas connected ");
    			Statement ps=con.createStatement();
    			ResultSet rs=ps.executeQuery(Query);
    			if(rs.next())
    				return true;
    			
    			con.close();
    			ps.close();
    	}
    	catch(Exception e) 
    	{
    		System.out.print(e);
    	}
    	return false;
    }
    
    
}