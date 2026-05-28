package hostel_pg;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.ArrayList;
import javax.swing.*;


public class tenant_dashboard extends JFrame implements ActionListener 
{
    JLabel title, cit, rooms, l1,l2,nn,Foods,Price;
    JComboBox<String> cityy, Rooms,Type,food;
    JComboBox<String> city1, Room1,type1;
    JLabel TS,City,op,date,out;
    JPanel jp1, jp2, p1, p2, p3, p4;
    String room[] = {"DAILY", "Monthly"};
    JTextField  a1,a2,a3,a4;
   
    String flat[]  = {"1 BHK", "2 BHK", "3 BHK", "4 BHK", "Single rooms"};
    String loc[] = {"Ground floor", "First floor", "Second floor", "Third floor", "Fourth floor"};
    String fd[] = {"Yes", "No"};
    JButton Apply,Reset,Filter,Resets,Refresh;

    JPanel jp3,jp4,header,jp5,jp6,jp7,jp8,jp9;
    String s1="";

    tenant_dashboard(String s1) 
    {    	
    	this.s1=s1;
        setTitle("TENANT DASHBOARD - "+s1);
        setSize(800, 800);
       
        setLayout(new BorderLayout()); 
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        header = new JPanel();
        header.setBackground(Color.cyan);
        add(header,BorderLayout.NORTH); 
        
        l1 = new JLabel(s1.toUpperCase()+" - TENANT DASHBOARD ");
        l1.setFont(new Font("Arial", Font.BOLD, 35));
        header.add(l1);
        
        
        
        jp1 = new JPanel();
        jp1.setBounds(0, 0, 800, 60); 
        jp1.setBackground(Color.LIGHT_GRAY);
        
        System.out.print(s1);
        
        jp2 = new JPanel();
        jp2.setBounds(40, 150, 700, 550);
        jp2.setLayout(new BorderLayout());
        
        JTabbedPane jtp = new JTabbedPane();
        p1 = new JPanel(new BorderLayout()); 
        p1.setBackground(null);
       
        p2 = new JPanel(); p2.setBackground(Color.white);
        p3 = new JPanel(); p3.setBackground(Color.white);
        p3.setLayout(new BorderLayout());
        p4 = new JPanel(); p4.setBackground(Color.pink);

        jtp.add("Choose Rooms ", p1);
        jtp.add("Booking History", p2);
        jtp.add("Wishlist", p3);
        jtp.add("Tab 4", p4);

        jp2.add(jtp, BorderLayout.CENTER);
        add(jp2);
         
		jp3 = new JPanel(new FlowLayout());
		jp3.setBackground(null);
		jp3.setLayout(new FlowLayout(FlowLayout.LEFT));
		p1.add(jp3,BorderLayout.NORTH);
		cit = new JLabel("City:");
		jp3.add(cit);
		
		cityy = new JComboBox<>(getCities());
		jp3.add(cityy);
		
		rooms = new JLabel("Charges Type:");
		jp3.add(rooms);
		
		Rooms = new JComboBox<>(room);
		jp3. add(Rooms);
		
		
		TS =new JLabel("ROOM type");
		jp3.add(TS);
		
		Type =new JComboBox<>(flat);
		jp3.add(Type);
		
		Foods = new JLabel("Food :");
		jp3.add(Foods);
		
		food= new JComboBox<>(fd);
		jp3.add(food);
		
		Price =new JLabel("Price :");
		jp3.add(Price);
		a1=  new JTextField("Enter Amount ");
		a1.setColumns(10);
		a1.addFocusListener(new FocusAdapter() {
			public void focusGained(FocusEvent fe)
			{
				a1.setText("");
				
			}
		});
		jp3.add(a1);
		
		Apply = new JButton("Apply");
		jp3.add(Apply);
		Apply.addActionListener(this);
		

		Reset= new JButton("Reset Filter");
		jp3.add(Reset);
		Reset.addActionListener(this);
		
		
		 
		jp4 = new JPanel();
		jp4.setBackground(Color.cyan);
		jp4.setLayout(new GridLayout(0,5,10,10));
		JScrollPane jsp=new JScrollPane(jp4);
		p1.add(jsp,BorderLayout.CENTER);
		
		//adding items on Jpanel 4
		
		  
				jp7 = new JPanel(new FlowLayout());
				jp7.setBackground(null);
				jp7.setLayout(new FlowLayout(FlowLayout.LEFT));
				p2.add(jp7,BorderLayout.NORTH);
				
				
				
				
				City = new JLabel("City:");
				jp7.add(City);
				
				city1 = new JComboBox<>(getCities());
				jp7.add(city1);
				
				date = new JLabel("Date IN:");
				jp7.add(date);
				
				a4 = new JTextField("datein");
				a4.setColumns(10);
				a4.addFocusListener(new FocusAdapter(){
					public void focusGained(FocusEvent fe)
					{
						a4.setText("");
					}
				});
				jp7. add(a4);
				
				out = new JLabel("Date Out :");
				
				jp7.add(out);
				
				a3= new JTextField("leave");
				a3.setColumns(10);
				a3.addFocusListener(new FocusAdapter(){
					public void focusGained(FocusEvent fe)
					{
						a3.setText("");
					}
				});
				jp7.add(a3);
							
				Filter= new JButton("Filter");
				jp7.add(Filter);
				Filter.addActionListener(this);
				
				Resets=new JButton("Reset");
				jp7.add(Resets);
				Resets.addActionListener(this);
				
		
		jp6 = new JPanel(); 
		jp6.setLayout(new GridLayout(0, 5, 10, 10));
		JScrollPane jsp2 = new JScrollPane(jp6); 
		p2.add(jsp2, BorderLayout.CENTER);
		
	
		jp8 = new JPanel(new FlowLayout());
		jp8.setBackground(null);
		jp8.setLayout(new FlowLayout(FlowLayout.LEFT));
	    p3.add(jp8,BorderLayout.NORTH);
		
		
		Refresh= new JButton("REFRESH");
		jp8.add(Refresh);
		Refresh.addActionListener(this);	
		
		jp9 = new JPanel(); 
		jp9.setLayout(new GridLayout(0, 5, 10, 10));
		JScrollPane jsp3 = new JScrollPane(jp9); 
		p3.add(jsp3, BorderLayout.CENTER);
		
			
		
		
		selectData();
		fillData();
		Saved();
		
//		for(int i=0;i<=20;i++)
//		{
//			items ob=new items();
//			JPanel item1=ob.getitem();
//			jp4.add(item1);
//		}
		setVisible(true);
		
    }

    String[] getCities() 
    {
        ArrayList<String> list = new ArrayList<>();
        
        try (Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg", "root", "12345678");
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery("SELECT  city_name FROM city_master")) {
            while (r.next()) {
               list.add(r.getString(1));
            }
        } catch (Exception e) {
            System.out.println("DB Error: " + e.getMessage());
            list.add("No Cities Found");
        }
        return list.toArray(new String[0]);
    }
    void selectData() 
    {
    	items ob=new items();
		
    	
		jp4.removeAll();
		
		String sql = """
            select h.hostel_name, h.food, c.city_name, r.rent_type, r.rent,r.room_name, h.hostel_id, r.room_id
            from hostel h 
            JOIN city_master c ON h.city_id = c.city_id
            JOIN room_info r ON h.hostel_id = r.user_id
        """;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg", "root", "12345678");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

          
            while(rs.next()) {
                String hostelName = rs.getString("hostel_name");
                String food = rs.getString("food");
                String city = rs.getString("city_name");
                String rentType = rs.getString("rent_type");
                String rent = rs.getString("rent");
                String Rname =rs.getString("room_name");
                String id =rs.getString("room_id");
                
                String hostelId = rs.getString("hostel_id");
               

                JPanel item1=ob.getitem(hostelName,food,rent,city,rentType,Rname,id,s1);
        		jp4.add(item1);
                
        		
                System.out.println(
                    "\nHostel: " + hostelName +
                    ", Food: " + food +
                    ", City: " + city +
                    ", Rent Type: " + rentType +
                    ", Rent: " + rent +
                    ", Roomname :"+ Rname +
                    ", room_id :"+ id+
                    ", Hostel ID: " + hostelId
                );
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
        repaint();
		revalidate();
    }
    
    void fillData()
    {
    	items ob=new items();

    	jp6.removeAll();
    	String query="select booking_info.id,hostel_name,datein,dateout,city_name,tenent_user,status from booking_info join room_info on room_info.room_id=booking_info.room_id join user_hostel on user_hostel.user_name=room_info.username join hostel on user_hostel.hostel_id=hostel.hostel_id join city_master on city_master.city_id=hostel.city_id where tenent_user='"+s1+"'";
    	System.out.println(query);
//    	String query= """ 
//    			select booking_info.id,hostel_name,datein,dateout,city_name,tenent_user from booking_info
//    		     join room_info on room_info.room_id=booking_info.room_id
//    		     join user_hostel on user_hostel.user_name=room_info.username
//    		     join hostel on user_hostel.hostel_id=hostel.hostel_id
//    		     join city_master on city_master.city_id=hostel.city_id 
//    		     where tenent_user;
//    		     """;
//    	
    	 try {
             Class.forName("com.mysql.cj.jdbc.Driver");
             Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg", "root", "12345678");
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query);

             while(rs.next()) {
            	 
                 String id = rs.getString("id");
                 String hostel_name = rs.getString("hostel_name");
                 String dateIn= rs.getString("datein");
                 String dateout = rs.getString("dateout");
                 String city_name  = rs.getString("city_name");
                 String tenent_user =rs.getString("tenent_user");
                String status =rs.getString("status");
                 
                

                 JPanel item2=ob.getStays(id,hostel_name,dateIn,dateout,city_name,tenent_user,status);
          		 jp6.add(item2);
                 
         		
                 System.out.println(
                     "\nid: " +id +
                     ", hostel_name: " + hostel_name +
                     ", datein: " + dateIn +
                     ", dateout: " + dateout +
                     ", city_name: " + city_name +
                     ", tenent_user :"+ tenent_user 
                    
                 );
             }
         		
             

             rs.close();
             st.close();
             con.close();

         } catch (Exception e) {
             System.out.println("Error: " + e);
         }
         repaint();
 		revalidate();
 		
    	
}

    	
    
    
    void selectData(String sql) 
    {
    	items ob=new items();
		jp4.removeAll();
		
		System.out.println("Function Called ");
		System.out.println(sql);
		try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg", "root", "12345678");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

          

            while(rs.next()) {
                String hostelName = rs.getString("hostel_name");
                String food = rs.getString("food");
                String city = rs.getString("city_name");
                String rentType = rs.getString("rent_type");
                String rent = rs.getString("rent");
                String Rname =rs.getString("room_name");
                String id =rs.getString("room_id");
                String hostelId = rs.getString("hostel_id");
               

                JPanel item1=ob.getitem(hostelName,food,rent,city,rentType,Rname,id,s1);
        		jp4.add(item1);
                
                System.out.println(
                    "Hostel: " + hostelName +
                    ", Food: " + food +
                    ", City: " + city +
                    ", Rent Type: " + rentType +
                    ", Rent: " + rent +
                    ", Roomname :"+ Rname +
                     ", room_id :"+ id+
                    ", Hostel ID: " + hostelId
                );
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
		repaint();
		revalidate();
    }
   
  void filldata(String query1) 
  {
  	items ob1=new items();
		jp6.removeAll();
		
		System.out.println("Function Called ");
		System.out.println(query1);
		try {
          Class.forName("com.mysql.cj.jdbc.Driver");
          Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg", "root", "12345678");
          Statement st = con.createStatement();
          ResultSet rs = st.executeQuery(query1);

        

          while(rs.next()) {
          	 String id = rs.getString("id");
               String hostel_name = rs.getString("hostel_name");
               String dateIn= rs.getString("datein");
               String dateout = rs.getString("dateout");
               String city_name  = rs.getString("city_name");
               String tenent_user =rs.getString("tenent_user");
             String Staus=rs.getString("Status");

              JPanel item2=ob1.getStays(id,hostel_name,dateIn,dateout,city_name,tenent_user,Staus);
     		jp6.add(item2);
              
      		 System.out.println(
                      "\nid: " +id +
                       ", hostel_name: " + hostel_name +
                       ", datein: " + dateIn +
                       ", dateout: " + dateout +
                       ", city_name: " + city_name +
                       ", tenent_user :"+ tenent_user 
                      
                   );
          }

          rs.close();
          st.close();
          con.close();

      } catch (Exception e) {
          System.out.println("Error: " + e);
      }
		repaint();
		revalidate();
}
//  void wishlist(JPanel jp9 ,String sql)
//  {
//	  items ob=new items();
//	 
//	  try {
//          Class.forName("com.mysql.cj.jdbc.Driver");
//          Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg", "root", "12345678");
//          Statement st = con.createStatement();
//          ResultSet rs = st.executeQuery(sql);
//
//        
//          while(rs.next()) {
//              String hostelName = rs.getString("hostel_name");
//              String food = rs.getString("food");
//              String city = rs.getString("city_name");
//              String rentType = rs.getString("rent_type");
//              String rent = rs.getString("rent");
//              String Rname =rs.getString("room_name");
//              String id =rs.getString("room_id");
//              String wid=rs.getString("w_id");
//              
//              String hostelId = rs.getString("hostel_id");
//             
//
//              JPanel item1=ob.getwishlist(hostelName,food,rent,city,rentType,Rname,id,s1,wid);
//      		  jp9.add(item1);
//              
//      		
//              System.out.println(
//                  "\nHostel: " + hostelName +
//                  ", Food: " + food +
//                  ", City: " + city +
//                  ", Rent Type: " + rentType +
//                  ", Rent: " + rent +
//                  ", Roomname :"+ Rname +
//                  ", room_id :"+ id+
//                  ", Hostel ID: " + hostelId +
//                  ", w_id : " + wid
//                  
//              );
//          }
//
//          rs.close();
//          st.close();
//          con.close();
//
//      } catch (Exception e) {
//          System.out.println("Error: " + e);
//      }
//      repaint();
//	  revalidate();
//  }
  void Saved()
  {
	  items ob=new items();
		
  	
		jp9.removeAll();
		
		String tenantId = s1.substring(s1.indexOf('_') + 1);

	    String sql =
	            "SELECT h.hostel_name, h.food, c.city_name, " +
	            "r.rent_type, r.rent, r.room_name, " +
	            "h.hostel_id, r.room_id , w.w_id " +
	            "FROM wishlist w " +
	            "JOIN room_info r ON w.room_id = r.room_id " +
	            "JOIN hostel h ON h.hostel_id = r.user_id " +
	            "JOIN city_master c ON h.city_id = c.city_id " +
	            "WHERE w.tenant_id = " + tenantId;
	    
	    System.out.println(sql);

      try {
          Class.forName("com.mysql.cj.jdbc.Driver");
          Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg", "root", "12345678");
          Statement st = con.createStatement();
          ResultSet rs = st.executeQuery(sql);

        
          while(rs.next()) {
              String hostelName = rs.getString("hostel_name");
              String food = rs.getString("food");
              String city = rs.getString("city_name");
              String rentType = rs.getString("rent_type");
              String rent = rs.getString("rent");
              String Rname =rs.getString("room_name");
              String id =rs.getString("room_id");
              String wid=rs.getString("w_id");
              
              String hostelId = rs.getString("hostel_id");
             

              JPanel item1=ob.getSaved(hostelName,food,rent,city,rentType,Rname,id,s1,wid);
      		  jp9.add(item1);
              
      		
              System.out.println(
                  "\nHostel: " + hostelName +
                  ", Food: " + food +
                  ", City: " + city +
                  ", Rent Type: " + rentType +
                  ", Rent: " + rent +
                  ", Roomname :"+ Rname +
                  ", room_id :"+ id+
                  ", Hostel ID: " + hostelId +
                  ", w_id : " + wid
                  
              );
          }

          rs.close();
          st.close();
          con.close();

      } catch (Exception e) {
          System.out.println("Error: " + e);
      }
      repaint();
	  revalidate();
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
    
  

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == Apply) {
            String selected = (String) cityy.getSelectedItem();
            String rentType = (String) Rooms.getSelectedItem();
            String roomType = (String) Type.getSelectedItem();
            String foodType = (String) food.getSelectedItem();
            String price = a1.getText().trim();

            
            String Query =
            		"SELECT h.hostel_name,h.hostel_id,room_name, h.food, r.room_id ,r.rent_type, c.city_name, r.room_type, r.rent " +
                    "FROM hostel h " +
                    "JOIN city_master c ON h.city_id = c.city_id " +
                    "JOIN room_info r ON h.hostel_id = r.user_id " + 
                    "WHERE c.city_name = '" + selected + "' " + 
                    "AND r.rent_type = '" + rentType + "' " +
                    "AND r.room_type = '" + roomType + "' " +
                    "AND h.food = '" + foodType + "' " +
                    "AND r.rent <= " + price +"";
            modify(Query);
      
            selectData(Query);
         
        }
        if(e.getSource()==Reset)
        {
        	selectData();
        }
        
      
        if (e.getSource() == Filter) {
         String cityes = (String) cityy.getSelectedItem();
         String datein =  a4.getText().trim();
            String Out = a3.getText().trim();
          

            
            String query1 = 
            	    "SELECT b.id, h.hostel_name, b.datein, b.dateout, c.city_name, b.tenent_user " +
            	    "FROM booking_info b " +
            	    "JOIN room_info r ON r.room_id = b.room_id " +
            	    "JOIN user_hostel uh ON uh.user_name = r.username " +
            	    "JOIN hostel h ON uh.hostel_id = h.hostel_id " +
            	    "JOIN city_master c ON c.city_id = h.city_id " + 
            	    "WHERE c.city_name = '" + cityes + "' " + 
            	    "AND (b.datein = '" + datein + "' OR b.dateout = '" + Out + "')";

           		System.out.println();
               filldata(query1);           
        } 
        if(e.getSource()==Resets)
        {
        	fillData();
        	
        }
        if(e.getSource()==Refresh)
        {
        	Saved();
        }
    
    }

    public static void main(String[] args) {
        new tenant_dashboard("");
    }
}
