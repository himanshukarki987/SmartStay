package hostel_pg;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.*;
import javax.swing.table.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class hostel_dashboard extends JFrame implements ActionListener, ItemListener {
    JPanel jp1, jp2, p1, p2, p3, p4,header,jp3,jp5,jp6,jp7;
    JLabel l1, Room, type, location, balcony, Amount, name;
    JTabbedPane jtp;
    JComboBox<String> Locat, Rooms, balc,a2;
    JTextField Amt, a1;
    String Types[] = {"1 BHK", "2 BHK", "3 BHK", "4 BHK", "Single rooms"};
    String loc[] = {"Ground floor", "First floor", "Second floor", "Third floor", "Fourth floor"};
    String BAL[] = {"Yes", "No"};
    String DR [] = {"Room 1","Room 2","Room3","Room 4","Room5"};
    JRadioButton Day, Monthly;
    JRadioButton rooms,occu;
    JRadioButton Pending,Approv,Decline;
    ButtonGroup Rental,Requests;
    JButton Submit, Delete,updatebtn;
    String user="";
    DefaultComboBoxModel<String> dcm;
    JTable Jt1;
    DefaultTableModel dtm;
    JScrollPane jsp;
    JPanel tablePanel;
    private int row;
    module ob;
    JLabel month,act;
    JTextField r1,o1,m1,ac;
    
    hostel_dashboard(String s1) 
    {
    	user=s1;
        setTitle("DASHBOARD");
        setSize(800, 800);
        
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        header = new JPanel();
        header.setBackground(Color.cyan);
        add(header,BorderLayout.NORTH); 
        
        l1 = new JLabel(user.toUpperCase()+" - HOSTEL DASHBOARD");
        l1.setFont(new Font("Arial", Font.BOLD, 35));
        header.add(l1);

       
        jp1 = new JPanel();
        jp1.setBounds(0, 0, 800, 100);
        jp1.setBackground(Color.LIGHT_GRAY);

        jp2 = new JPanel();
        jp2.setBounds(50, 120, 700, 600);
        jp2.setLayout(new BorderLayout());
       
       // jp2.setBackground(Color.CYAN);

        JTabbedPane jtp = new JTabbedPane();
        p1 = new JPanel(null); 
        p1.setBackground(null);

        p2 = new JPanel(null); p2.setBackground(Color.CYAN);
        p2.setLayout(new BorderLayout());
        
        p3 = new JPanel(null); p3.setBackground(Color.DARK_GRAY);
        p4 = new JPanel(null); p4.setBackground(Color.PINK);

        jtp.add("Room Configuration", p1);
        jtp.add("Analytics Dashboard", p2);
        jtp.add("Requests", p3);
        jtp.add("Tab 4", p4);
        jp2.add(jtp,BorderLayout.CENTER);
        add(jp2);
        

        Day =new JRadioButton("Day Rent");
        Day.setBounds(130, 30, 150, 30);
        Day.addItemListener(this);
        
        Monthly = new JRadioButton("Monthly Rent");
        Monthly.setBounds(320, 30, 150, 35);
        Monthly.addItemListener(this);
        
        Rental = new ButtonGroup();
        Rental.add(Day);
        Rental.add(Monthly);
        p1.add(Day);
        p1.add(Monthly);

       		
        name = new JLabel("Room Name:");
        name.setBounds(20, 80, 100, 25);
        p1.add(name);
        
//        a1= new JTextField();
//        a1.setBounds(130, 80, 100, 25);
//        p1.add(a1);

        dcm=new DefaultComboBoxModel<>();
        dcm.addElement("Select Room ");
        a2 = new JComboBox<>(dcm);
        a2.setBounds(130, 80, 130, 25);
        p1.add(a2);

        Amount = new JLabel("Rent Amount:");
        Amount.setBounds(350, 80, 100, 25);
        p1.add(Amount);

        Amt = new JTextField();
        Amt.setBounds(460, 80, 150, 25);
        p1.add(Amt);

        
        Room = new JLabel("Room Type:");
        Room.setBounds(20, 130, 100, 25);
        p1.add(Room);

        Rooms = new JComboBox<>(Types);
        Rooms.setBounds(130, 130, 150, 25);
        p1.add(Rooms);

        location = new JLabel("Location:");
        location.setBounds(350, 130, 100, 25);
        p1.add(location);

        Locat = new JComboBox<>(loc);
        Locat.setBounds(460, 130, 150, 25);
        p1.add(Locat);

        
        balcony = new JLabel("Balcony:");
        balcony.setBounds(20, 180, 100, 25);
        p1.add(balcony);

        balc = new JComboBox<>(BAL);
        balc.setBounds(130, 180, 150, 25);
        p1.add(balc);

      
        Submit = new JButton("Submit");
        Submit.setBounds(130, 250, 100, 30);
        Submit.addActionListener(this);
        p1.add(Submit);

        Delete = new JButton("Delete");
        Delete.setBounds(260, 250, 100, 30);
        Delete.addActionListener(this);
        p1.add(Delete);
        

        updatebtn = new JButton("Udate");
        updatebtn.setBounds(320, 300, 100, 30);
        updatebtn.addActionListener(this);
        p1.add(updatebtn);
        
        dtm = new DefaultTableModel(
                new String[]{" ID", "Room Name", "Rent Amount", "Room Type", "Location", "Balcony","Rent Type"}, 0);
        Jt1 = new JTable(dtm);
        Jt1.addMouseListener(new MouseAdapter() {
        	
        	public void mouseClicked(MouseEvent me)
        	{
        		row=Jt1.getSelectedRow();
        		a2.setSelectedItem(dtm.getValueAt(row, 1).toString());
        		Amt.setText(dtm.getValueAt(row, 2).toString());
        		Rooms.setSelectedItem(dtm.getValueAt(row, 3).toString());
        		Locat.setSelectedItem(dtm.getValueAt(row, 4).toString());
        		balc.setSelectedItem(dtm.getValueAt(row, 5).toString());
        		
        		
        		String rt=dtm.getValueAt(row, 6).toString();
        		if(rt.equals("Daily"))
        			Day.setSelected(true);
        		else
        			Monthly.setSelected(true);
      
        	}
        	
        });

        jsp = new JScrollPane(Jt1);
        jsp.setBounds(20, 20, 700, 250);
        
        
        tablePanel = new JPanel(null); 
        tablePanel.setBounds(20, 320, 740, 280); 
        
        tablePanel.add(jsp);
        p1.add(tablePanel);
        
        
        
      		jp3 = new JPanel(new FlowLayout(FlowLayout.LEFT));
      		p2.add(jp3,BorderLayout.NORTH);	
      		
      		rooms =new JRadioButton("Total Rooms");
           // rooms.setBounds(130, 30, 150, 30);
      		rooms.addItemListener(new ItemListener() {
				@Override
				public void itemStateChanged(ItemEvent e) {
					if(e.getStateChange() == ItemEvent.SELECTED)
					{
					  hostelData();
					}
				}
            	
            });
            
            occu = new JRadioButton("Occupied Rooms");
           // Monthly.setBounds(320, 30, 150, 35);
            occu.addItemListener(new ItemListener() {
				@Override
				public void itemStateChanged(ItemEvent e) {
					if(e.getStateChange() == ItemEvent.SELECTED)
					{
						occupied_rooms();
					}
				}
            	
            });
            
            Rental = new ButtonGroup();
            Rental.add(rooms);
            Rental.add(occu);
            jp3.add(rooms);
            jp3.add(occu);
      		
            
           
      		
            jp5 = new JPanel(); 
    		jp5.setLayout(new GridLayout(0, 5, 10, 10));
    		JScrollPane jsp2 = new JScrollPane(jp5); 
    		p2.add(jsp2, BorderLayout.CENTER);
    		
    		p3.setLayout(new BorderLayout());
    		jp7 = new JPanel(new FlowLayout(FlowLayout.LEFT));
      		p3.add(jp7,BorderLayout.NORTH);	
      		
      		
      		Pending =new JRadioButton("Pending Req");
          
            Pending.addItemListener(new ItemListener() {
            	@Override
            	public void itemStateChanged(ItemEvent e) {
            		if(e.getStateChange()== ItemEvent.SELECTED)
            		{
            			Request();
            		}
        
            		
            	}

            });
            
        Approv = new JRadioButton("Approv Req");
          
           Approv.addItemListener(new ItemListener() {
         	
           	@Override
        	public void itemStateChanged(ItemEvent e) {
      		if(e.getStateChange()== ItemEvent.SELECTED)
          		{
            			Approve();
            		}
            		
            	}

            });
            
            Decline =new JRadioButton("Decline Req");
            Decline.addItemListener(new ItemListener() {
            	@Override
            	public void itemStateChanged(ItemEvent e) {
            	if(e.getStateChange()== ItemEvent.SELECTED)
          		{
            		
            		Decline();
          		}
            }
    });
            
            Requests = new ButtonGroup();
            Requests.add(Pending);
            Requests.add(Approv);
            Requests.add(Decline);
            jp7.add(Pending);
            jp7.add(Approv);
            jp7.add(Decline);
    		
    		
    		jp6 = new JPanel();
    		jp6.setLayout(new GridLayout(0,5,10,10));
    		JScrollPane jsp3=new JScrollPane(jp6);
    		p3.add(jsp3,BorderLayout.CENTER);
      		

        selectData();
        hostelData();
        Request();
        setVisible(true);
    }

  
    public void itemStateChanged(ItemEvent ie)
    {
    	String query = "";
    	String query1 ="";
    	
        if(Day.isSelected()) 
        {
        	dcm.removeAllElements();
            query = "select user_name, day_rent from user_hostel join hostel on user_hostel.hostel_id=hostel.hostel_id where user_hostel.user_name='"+user+"'";
            //int k=(int)Double.parseDouble(getRooms(query));
            System.out.print(query);
            int k = Integer.parseInt(getRooms(query));

            dcm.addElement("Select Room ");
            for(int i=1;i<=k;i++)
            	dcm.addElement("Room "+i);
        }    
        else if (Monthly.isSelected()) 
        {
        	dcm.removeAllElements();
        	query = "select user_name, monthly_rent from user_hostel join hostel on user_hostel.hostel_id=hostel.hostel_id where user_hostel.user_name='"+user+"'";
        	//int k=(int)Double.parseDouble(getRooms(query1));
            System.out.println(query);
        	int k = Integer.parseInt(getRooms(query));

            dcm.addElement("Select Room ");
            for(int i=1;i<=k;i++)
            	dcm.addElement("Room "+i);
        }
        selectData();
    }
    
    String getRooms(String query)
    {
    	String rooms="0";
    	try 
        {
        	Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg", "root", "12345678");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);
            if(rs.next()) {
            	 rooms=rs.getString(2);
            }

            con.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
       
        
        return rooms;
    }

    public void selectData() {
        dtm.setRowCount(0);
        
        String query="SELECT room_id, room_name, rent, room_type, location, balcony, rent_type FROM room_info where user_id='"+user.substring(user.indexOf("_")+1)+"'";
        
        if(Day.isSelected())
        	query="SELECT room_id, room_name, rent, room_type, location, balcony, rent_type FROM room_info where user_id="+user.substring(user.indexOf("_")+1)+" and rent_type='Daily'";
        
        else if(Monthly.isSelected())
        	query="SELECT room_id, room_name, rent, room_type, location, balcony, rent_type FROM room_info where user_id="+user.substring(user.indexOf("_")+1)+" and rent_type='Monthly'";
        
        System.out.println(query);
        ob = new module();
        ob.FillJTable(dtm, query);
    }
    
    void hostelData() 
    {
    	items ob=new items();
    	
    	
		jp5.removeAll();
		
		String sql ="SELECT room_id, room_name, rent, room_type, location, balcony, rent_type FROM room_info where user_id='"+user.substring(user.indexOf("_")+1)+"'";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg", "root", "12345678");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            
            while(rs.next()) {
           	 
                String id = rs.getString("room_id");
                String name = rs.getString("room_name");
                String rent= rs.getString("rent");
                String type= rs.getString("room_type");
                String locat = rs.getString("location");
                String balcony  = rs.getString("balcony");
                String Rent_type =rs.getString("rent_type");
               
                
			
                JPanel item2=ob.getTotalRooms(id,name, rent, type, locat, balcony, Rent_type);
                jp5.add(item2);
     		 
                System.out.println(
                    "\nroom_id: " +id +
                    ", room_name: " + name +
                    ", rent: " + rent +
                    ", roomtype: " + type +
                    ", location: " + locat +
                     ", balcony: " + balcony +
                    ", rent_type :"+ Rent_type
                		);
     		 
            }

            rs.close();
            st.close();
            con.close();

       
            }catch (Exception e) {
            System.out.println("Error: " + e);
        }
		 repaint();
		revalidate();
    }
	void occupied_rooms()
	{
		items ob=new items();
		 jp5.removeAll();
		String sql ="SELECT room_info.room_id, room_name, rent, room_type, location, balcony, rent_type FROM room_info join booking_info on booking_info.room_id=room_info.room_id WHERE CURRENT_DATE BETWEEN datein AND dateout  AND room_info.user_id='" + user.substring(user.indexOf('_')+1) + "'";
		System.out.print(sql);
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg", "root", "12345678");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            
            while(rs.next()) {
           	 
                String room_id = rs.getString("room_id");
                String id=rs.getString("id");
                String name = rs.getString("room_name");
                String rent= rs.getString("rent");
                String type= rs.getString("room_type");
                String locat = rs.getString("location");
                String balcony  = rs.getString("balcony");
                String Rent_type =rs.getString("rent_type");
                String Status =rs.getString("status");
                
			
                JPanel item3=ob.getRequest(room_id,id,name, rent, type, locat, balcony, Rent_type,Status);
                jp5.add(item3);
     		 
                System.out.println(
                		
                    "\nroom_id: " +room_id +
                     ", id: " + id +
                    ", room_name: " + name +
                    ", rent: " + rent +
                    ", room_type: " + type +
                    ", location: " + locat +
                     ", balcony: " + balcony +
                    ", rent_type :"+ Rent_type
                		);
     		 
            }

            rs.close();
            st.close();
            con.close();

       
            }catch (Exception e) {
            System.out.println("Error: " + e);
        }
		repaint();
		revalidate();
	}
 
    void Request()
    {
    	items ob=new items();
    	jp6.removeAll();
		String sql ="SELECT booking_info.id,room_info.room_id, room_name, rent, room_type, location, balcony, rent_type,booking_info.status  FROM room_info join booking_info on booking_info.room_id=room_info.room_id WHERE booking_info.status='pending' AND room_info.user_id='" + user.substring(user.indexOf('_')+1) + "'";
		System.out.println("Pending Query - "+sql);
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg", "root", "12345678");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            
            while(rs.next()) {
           	 
                String room_id = rs.getString("room_id");
                String id=rs.getString("id");
                String name = rs.getString("room_name");
                String rent= rs.getString("rent");
                String type= rs.getString("room_type");
                String locat = rs.getString("location");
                String balcony  = rs.getString("balcony");
                String Rent_type =rs.getString("rent_type");
                String Status =rs.getString("status");
                
			
                JPanel item3=ob.getRequest(room_id,id,name, rent, type, locat, balcony, Rent_type,Status);
                jp6.add(item3);
     		 
                System.out.println(
                    "\nroom_id: " +room_id +
                    ", id: " + id +
                    ", room_name: " + name +
                    ", rent: " + rent +
                    ", room_type: " + type +
                    ", location: " + locat +
                     ", balcony: " + balcony +
                    ", rent_type :"+ Rent_type +
                    ",Status :"+ Status 
                		);
     		 
            }

            rs.close();
            st.close();
            con.close();

       
            }catch (Exception e) {
            System.out.println("Error: " + e);
        }
		repaint();
		revalidate();
    }
    
    void Approve()
    {
        items ob = new items();

        jp6.removeAll();

        String sql =
        "SELECT booking_info.id,room_info.room_id, room_name, rent, room_type, " +
        "location, balcony, rent_type ,booking_info.status " +
        "FROM room_info " +
        "JOIN booking_info ON booking_info.room_id = room_info.room_id " +
        
        "WHERE booking_info.status='Approved' " +
        "AND room_info.user_id='" +
        user.substring(user.indexOf('_')+1) + "'";

        System.out.println(sql);

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg", "root","12345678");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while(rs.next()) {
            	
            	 String room_id = rs.getString("room_id");
            	 String id=rs.getString("id");
                 String name = rs.getString("room_name");
                 String rent= rs.getString("rent");
                 String type= rs.getString("room_type");
                 String locat = rs.getString("location");
                 String balcony  = rs.getString("balcony");
                 String Rent_type =rs.getString("rent_type");
                 String Status =rs.getString("status");
            	JPanel item3=ob.getRequest(room_id,id,name, rent, type, locat, balcony, Rent_type,Status);
                jp6.add(item3);
     		 
                System.out.println(
                    "\nroom_id: " +room_id +
                    ", id: " + id +
                    ", room_name: " + name +
                    ", rent: " + rent +
                    ", room_type: " + type +
                    ", location: " + locat +
                     ", balcony: " + balcony +
                    ", rent_type :"+ Rent_type +
                    ", Status :"+ Status
                
                		);
            }

            rs.close();
            st.close();
            con.close();

        }
        catch (Exception e) {
            System.out.println("Error: " + e);
        }

        repaint();
        revalidate();
    }
    
    void Decline()
    {
        items ob = new items();

        jp6.removeAll();

        String sql =
        "SELECT booking_info.id,room_info.room_id, room_name, rent, room_type, " +
        "location, balcony, rent_type ,booking_info.status " +
        "FROM room_info " +
        "JOIN booking_info ON booking_info.room_id = room_info.room_id " +
        "WHERE booking_info.status='Decline' " +
        "AND room_info.user_id='" +
        user.substring(user.indexOf('_')+1) + "'";

        System.out.println(sql);

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg", "root","12345678");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while(rs.next()) {
            	
            	 String room_id = rs.getString("room_id");
            	 String id=rs.getString("id");
                 String name = rs.getString("room_name");
                 String rent= rs.getString("rent");
                 String type= rs.getString("room_type");
                 String locat = rs.getString("location");
                 String balcony  = rs.getString("balcony");
                 String Rent_type =rs.getString("rent_type");
                 String Status =rs.getString("status");
            	JPanel item3=ob.getRequest(room_id,id,name, rent, type, locat, balcony, Rent_type,Status);
                jp6.add(item3);
     		 
                System.out.println(
                    "\nroom_id: " +room_id +
                    ", id: " + id +
                    ", room_name: " + name +
                    ", rent: " + rent +
                    ", room_type: " + type +
                    ", location: " + locat +
                     ", balcony: " + balcony +
                    ", rent_type :"+ Rent_type +
                    ", Status :"+ Status
                    
                		);
            }

            rs.close();
            st.close();
            con.close();

        }
        catch (Exception e) {
            System.out.println("Error: " + e);
        }

        repaint();
        revalidate();
    }
    
    
    
    boolean isExist(String Query) 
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
	@Override
	public void actionPerformed(ActionEvent e) 
	{
	    if (e.getSource() == Submit) 
	    {
	    	String query="";
	    	
	    		String rent_type="";
	    	    
	    		String roomName = (String) a2.getSelectedItem();
	    	    String roomType = (String) Rooms.getSelectedItem();
	    	    String loc = (String) Locat.getSelectedItem();
	    	    String balconyVal = (String) balc.getSelectedItem();
	    	    String rent = Amt.getText().trim();
	    	    String user_id=user.substring(user.indexOf("_")+1);
	    	   
	    	    if(Day.isSelected())
	    	    	rent_type="Daily";
	    	    else if(Monthly.isSelected())
	    	    	rent_type="Monthly";
	    	    
	    	    query="select * from room_info where username='"+user+"' and room_name='"+roomName+"' and rent_type='"+rent_type+"'";
	    	    System.out.println(query);
	    	    if(isExist(query))
	    	    {
	    	    	JOptionPane.showConfirmDialog(this,"This Record Already Exist, Update for Change","Confirm",JOptionPane.OK_CANCEL_OPTION);
	    	    	return;
	    	    }
	    	    
	    	    
	    	    
	    	    
	    	    query = "INSERT INTO room_info (room_name, room_type, rent, location, balcony, username, user_id, rent_type) VALUES ('"
	    	            + roomName + "', '"
	    	            + roomType + "', "
	    	            + rent + ", '"
	    	            + loc + "', '"
	    	            + balconyVal + "', '"
	    	            + user + "',"+user_id+",'"+rent_type+"')";

	    	    modify(query);
	    	    selectData();
	    	    System.out.println(query);
	    }
	    if (e.getSource() == updatebtn) {
	    	
	    	String rentType = "";
	    	if (Day.isSelected()) {
	    	    rentType = "Daily";
	    	} else if (Monthly.isSelected()) {
	    	    rentType = "Monthly";
	    	}

	    	
	    	int user_id = Integer.parseInt(dtm.getValueAt(row, 0).toString());


	    	String query = "UPDATE room_info SET " +
	                "room_name='" + a2.getSelectedItem() + "', " +
	                "room_type='" + Rooms.getSelectedItem() + "', " +
	                "rent=" + Amt.getText().trim() + ", " +
	                "location='" + Locat.getSelectedItem() + "', " +
	                "balcony='" + balc.getSelectedItem() + "', " +
	                "rent_type='" + rentType + "' " +
	                "WHERE room_id=" + user_id;

            System.out.println(query);
            modify(query);
            selectData();
        }
if (e.getSource() == Delete) {
	    	
//	    	String rentType = "";
//    	if (Day.isSelected()) {
//    	    rentType = "Daily";
//	    	} else if (Monthly.isSelected()) {
//    	    rentType = "Monthly";
//   	}
//
//	    	
//	    	int id = Integer.parseInt(dtm.getValueAt(row, 0).toString());
//
//
//	    	String query = "Delete from room_info WHERE " +
//	                
//	                "WHERE id=" + id;
//
//            
//            modify(query);
//            selectData();
        }
		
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

    public static void main(String[] args) {
        new hostel_dashboard("");
    }
}



