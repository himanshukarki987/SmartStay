package hostel_pg;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.*;

public class hostel_Reg extends JFrame implements ActionListener {

	// ===================== FORM LABELS =====================
    JLabel lHostelName, lDateReg, lAddress, lCity, lState, lPincode, lRooms,extra;
    JLabel lDayRent, lMonthlyRent, lFood, lOwner, lMobile, lAadhar, lOwnerAddress;
    JLabel lOwnerCity, lOwnerState, lOwnerPin, lDOJ;

 // ===================== COMBO BOXES =====================
    JComboBox<String> cityy, stateBox, cityyy, state;

 // ===================== TEXT FIELDS =====================
    JTextField tHostelName, tDateReg, tAddress, tPincode, tRooms;
    JTextField tDayRent, tMonthlyRent, tOwner, tMobile, tAadhar;
    JTextField tOwnerAddress, tOwnerPin, tDOJ,eextra;

    // ===================== RADIO BUTTONS =====================
    JRadioButton yes, no;
    ButtonGroup foodGroup;

 // ===================== BUTTONS =====================
    JButton submit, reset ,update ,delete,hostel_owner;

    // ===================== TABLES =====================
    JTable Jt1, Jt2;
    JScrollPane jsp, jsp2;
    DefaultTableModel dtm, dtm2;

    JPanel tablePanel;
	private int row;

	String oa="";
 // ===================== DB CREDENTIALS =====================
   // private static final String DB_URL = "jdbc:mysql://localhost:3306/hostelpg";
   // private static final String DB_USER = "root";
  //  private static final String DB_PASS = "12345678";

    
    // ===========================================================
    	    //                        CONSTRUCTOR
    	    // ===========================================================
    public hostel_Reg() {
    	this.getContentPane().setBackground(new Color(224,255,255));
        setTitle("Hostel / PG Registration Form");
        setSize(1350, 700);
        setLayout(null);
  

        JLabel heading = new JLabel("HOSTEL / PG REGISTRATION FORM");
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        heading.setBounds(20, 20, 1400, 40);
        add(heading);

        lHostelName = new JLabel("Hostel Name:");
        lHostelName.setBounds(40, 80, 100, 30);
        add(lHostelName);

        tHostelName = new JTextField();
        tHostelName.setBounds(150, 80, 140, 30);
        add(tHostelName);

        lDateReg = new JLabel("Date Registered:");
        lDateReg.setBounds(310, 80, 120, 30);
        add(lDateReg);

        tDateReg = new JTextField();
        tDateReg.setBounds(430, 80, 150, 30);
        add(tDateReg);

        lAddress = new JLabel("Address:");
        lAddress.setBounds(40, 120, 100, 30);
        add(lAddress);

        tAddress = new JTextField();
        tAddress.setBounds(150, 120, 430, 30);
        add(tAddress);

        lCity = new JLabel("City:");
        lCity.setBounds(40, 160, 100, 30);
        add(lCity);

        cityy = new JComboBox<>(getCities());
        cityy.setBounds(150, 160, 140, 30);
        add(cityy);

        lState = new JLabel("State:");
        lState.setBounds(310, 160, 100, 30);
        add(lState);

        stateBox = new JComboBox<>(getStates());
        stateBox.setBounds(430, 160, 150, 30);
        add(stateBox);

        lPincode = new JLabel("Pin Code:");
        lPincode.setBounds(40, 200, 100, 30);
       // add(lPincode);

        tPincode = new JTextField();
        tPincode.setBounds(150, 200, 140, 30);
       // add(tPincode);

        lRooms = new JLabel("Rooms:");
        lRooms.setBounds(310, 200, 100, 30);
        add(lRooms);

        tRooms = new JTextField();
        tRooms.setBounds(430, 200, 150, 30);
        add(tRooms);

        lDayRent = new JLabel("Day Rental:");
        lDayRent.setBounds(40, 240, 100, 30);
        add(lDayRent);

        tDayRent = new JTextField();
        tDayRent.setBounds(150, 240, 140, 30);
        add(tDayRent);

        lMonthlyRent = new JLabel("Monthly Rental:");
        lMonthlyRent.setBounds(310, 240, 120, 30);
        add(lMonthlyRent);

        tMonthlyRent = new JTextField();
        tMonthlyRent.setBounds(430, 240, 150, 30);
        add(tMonthlyRent);

        lFood = new JLabel("Food:");
        lFood.setBounds(40, 200, 100, 30);
        add(lFood);

        yes = new JRadioButton("Yes");
        yes.setBounds(150, 200, 60, 30);
        no = new JRadioButton("No");
        no.setBounds(220, 200, 60, 30);

        foodGroup = new ButtonGroup();
        foodGroup.add(yes);
        foodGroup.add(no);

        add(yes);
        add(no);
        
        extra = new JLabel("Filter :");
        extra.setBounds(1080, 50, 150, 30);
        add(extra);

        eextra = new JTextField();
        eextra.setBounds(1120, 50, 150, 30);
        eextra.addKeyListener(new KeyAdapter() {
        	
        	public void keyReleased(KeyEvent me)
        	{
        		String val=eextra.getText();
        		selectData(val);
        	} 		
        });
        add(eextra);
        
        
        
        // =============== OWNER DETAILS ==================

        lOwner = new JLabel("Owner Name:");
        lOwner.setBounds(40, 330, 100, 30);
        //add(lOwner);

        tOwner = new JTextField();
        tOwner.setBounds(150, 330, 430, 30);
        //add(tOwner);

        lMobile = new JLabel("Mobile:");
        lMobile.setBounds(40, 370, 100, 30);
        //add(lMobile);

        tMobile = new JTextField();
        tMobile.setBounds(150, 370, 140, 30);
        //add(tMobile);

        lAadhar = new JLabel("Aadhar:");
        lAadhar.setBounds(310, 370, 100, 30);
       // add(lAadhar);

        tAadhar = new JTextField();
        tAadhar.setBounds(430, 370, 150, 30);
       // add(tAadhar);

        lOwnerAddress = new JLabel("Owner Address:");
        lOwnerAddress.setBounds(40, 410, 120, 30);
       // add(lOwnerAddress);

        tOwnerAddress = new JTextField();
        tOwnerAddress.setBounds(150, 410, 430, 30);
       // add(tOwnerAddress);

        lOwnerCity = new JLabel("Owner City:");
        lOwnerCity.setBounds(40, 450, 100, 30);
       // add(lOwnerCity);

        cityyy = new JComboBox<>(getCities());
        cityyy.setBounds(150, 450, 140, 30);
       // add(cityyy);

        lOwnerPin = new JLabel("Owner Pin:");
        lOwnerPin.setBounds(40, 490, 100, 30);
       // add(lOwnerPin);

        tOwnerPin = new JTextField();
        tOwnerPin.setBounds(150, 490, 140, 30);
      //  add(tOwnerPin);

        lDOJ = new JLabel("Join Date:");
        lDOJ.setBounds(310, 490, 100, 30);
       // add(lDOJ);

        tDOJ = new JTextField();
        tDOJ.setBounds(430, 490, 150, 30);
       // add(tDOJ);
        
        lOwnerState = new JLabel("Owner State:");
        lOwnerState.setBounds(310, 450, 100, 30);
       // add(lOwnerState);

        state = new JComboBox<>(getStates());
        state.setBounds(430, 450, 150, 30);
       // add(state);


        submit = new JButton("Submit");
        submit.setBounds(180, 560, 130, 40);
        reset = new JButton("Reset");
        reset.setBounds(340, 560, 130, 40);
        
        update =new JButton("Update");
        update.setBounds(180,600,130,40);
        
        delete= new JButton("Delete");
        delete.setBounds(340,600,130,40);

        submit.addActionListener(this);
        reset.addActionListener(this);
        
        hostel_owner= new JButton("Add hostel_owner");
        hostel_owner.setBounds(180, 400, 230, 40);
        hostel_owner.addActionListener(this);

        add(submit);
        add(reset);
        update.addActionListener(this);
        delete.addActionListener(this);
        add(update);
        add(delete);
        add(hostel_owner);

        tablePanel = new JPanel(null);
        tablePanel.setBounds(620, 80, 700, 520);
        add(tablePanel);

        dtm = new DefaultTableModel(
                new String[]{"Hostel ID", "Hostel Name", "City", "Monthly Rental", "Food", "Reg Date"}, 0);
        Jt1 = new JTable(dtm);
        Jt1.addMouseListener(new MouseAdapter() {
        	
        	public void mouseClicked(MouseEvent me)
        	{
        		row=Jt1.getSelectedRow();
        		String hostel_id=dtm.getValueAt(row, 0).toString();
        		System.out.println(hostel_id);
        		selectOwnerData(hostel_id);
        		fillHostelDetails(hostel_id);
        		
        	} 		
        });
        jsp = new JScrollPane(Jt1);
        jsp.setBounds(10, 10, 680, 320);
        tablePanel.add(jsp);

        dtm2 = new DefaultTableModel(
                new String[]{"Aadhar", "Owner", "Mobile", "City", "Join Date", "Pin"}, 0);
        Jt2 = new JTable(dtm2);
        jsp2 = new JScrollPane(Jt2);
        jsp2.setBounds(10, 350, 680, 140);
        tablePanel.add(jsp2);

        addWindowListener(new WindowAdapter() {
        	public void windowClosing(WindowEvent we) {
        		new user_personal();
        	}
        });
        
        selectData();
        setVisible(true);
    }

    String[] getCities() {
        ArrayList<String> list = new ArrayList<>();
        try (Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg ","root","12345678");
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery("SELECT city_id, city_name FROM city_master")) {
            while (r.next()) list.add(r.getString(2)+" "+r.getString(1));
        } catch (Exception e) {
        }
        return list.toArray(new String[0]);
    }

    String[] getStates() {
    	ArrayList<String> list = new ArrayList<>();
        try (Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg","root","12345678");
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery("SELECT distinct(state) FROM city_master")) {
            while (r.next()) list.add(r.getString(1));
        } catch (Exception e) {
        }
        return list.toArray(new String[0]);
    }

    void selectData() {
        dtm.setRowCount(0);
        String sql = """
                SELECT h.hostel_id, h.hostel_name, c.city_name,
                       h.monthly_rent, h.food, h.date_of_reg
                FROM hostel h
                JOIN city_master c ON h.city_id = c.city_id
                """;
        try (Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg","root","12345678");
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(sql)) {
            while (r.next()) {
                dtm.addRow(new Object[]{
                        r.getInt(1), r.getString(2),
                        r.getString(3), r.getString(4),
                        r.getString(5), r.getString(6)
                });
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    void selectData(String val) {
        dtm.setRowCount(0);
        
        String safeVal = val.replace("'", "''");

        String query = "SELECT h.hostel_id, h.hostel_name, c.city_name, h.monthly_rent, h.food, h.date_of_reg " +
                "FROM hostel h JOIN city_master c ON h.city_id = c.city_id " +
                "WHERE (h.hostel_id LIKE '%" + safeVal + "%' " + 
                "OR h.hostel_name LIKE '%" + safeVal + "%' " +
                "OR c.city_name LIKE '%" + safeVal + "%' " +
                "OR h.monthly_rent LIKE '%" + safeVal + "%' " +
                "OR h.date_of_reg LIKE '%" + safeVal + "%' " +
                "OR h.food LIKE '%" + safeVal + "%')";
        
     System.out.print(query);
        
        try (Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg","root","12345678");
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(query)) {
            while (r.next()) {
                dtm.addRow(new Object[]{
                        r.getInt(1), r.getString(2),
                        r.getString(3), r.getString(4),
                        r.getString(5), r.getString(6)
                });
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    
    void selectOwnerData(String hostel_id) {
        dtm2.setRowCount(0);
        String sql = "select distinct(aadhar_pk),name,mobile,city_name,date_of_joining, ownerpin from hostel_owner join hostel on hostel.hostel_id join city_master on city_master.city_id=hostel_owner.city_id where hostel_owner.hostel_id="+hostel_id;
        //System.out.println(sql);
        try (Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg","root","12345678");
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(sql)) {
            while (r.next()) {
                dtm2.addRow(new Object[]{
                        r.getString(1), r.getString(2),
                        r.getString(3), r.getString(4),
                        r.getString(5), r.getString(6)
                });
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    
    
    String getMaxHostelId() {
        String hid="0";
    	String sql = "select max(hostel_id) from hostel"; 
        		//System.out.println(sql);
        try (Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg","root","12345678");
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(sql)) { 
            if (r.next()) 
            	return r.getString(1);
            
        } catch (Exception e) {
            System.out.println(e);
        }
        return hid;
    }
    void fillHostelDetails(String hostel_id)
	{
        //  "SELECT  h.hostel_name, h.date_of_reg,h.address, c.city_name, c.state,c.pincode, h.day_rent,  h.monthly_rent, h.food FROM hostel h JOIN city_master c ON h.city_id = c.city_id WHERE h.hostel_id = "+hostel_id;
      //
    	String sql = "SELECT  h.hostel_name, h.date_of_reg,  h.address AS hostel_address, hc.city_name AS hostel_city, hc.state AS hostel_state, hc.pincode AS hostel_pincode, h.day_rent, h.monthly_rent, h.food, o.name  AS owner_name, o.mobile, o.aadhar_pk AS owner_aadhar, o.address AS owner_address, o.ownerpin, o.date_of_joining, oc.city_name AS owner_city, oc.state AS owner_state FROM hostel h LEFT JOIN city_master hc  ON h.city_id = hc.city_id LEFT JOIN hostel_owner o  ON h.hostel_id = o.hostel_id LEFT JOIN city_master oc   ON o.city_id = oc.city_id WHERE h.hostel_id = "+ hostel_id;
    	System.out.println(sql);
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg","root","12345678");
			System.out.println("Databas connected ");
			  Statement ps = con.createStatement();
			  ResultSet rs = ps.executeQuery(sql);
			System.out.println("Operation SuccessFull ");
			
            if (rs.next()) {
                // TEXT FIELDS
                tHostelName.setText(rs.getString("hostel_name"));
                tDateReg.setText(rs.getString("date_of_reg"));
                tAddress.setText(rs.getString("hostel_address"));
                tPincode.setText(rs.getString("hostel_pincode"));
                tDayRent.setText(rs.getString("day_rent"));
                tMonthlyRent.setText(rs.getString("monthly_rent"));
                tRooms.setText(String.valueOf(rs.getInt("day_rent")+rs.getInt("monthly_rent")));
                // COMBO BOXES
                cityy.setSelectedItem(rs.getString("hostel_city"));
                stateBox.setSelectedItem(rs.getString("hostel_state"));
                tOwner.setText(rs.getString("owner_name"));
                tMobile .setText(rs.getString("mobile"));
                tAadhar.setText(rs.getString("owner_aadhar"));
                oa=rs.getString("owner_aadhar");
                tOwnerAddress .setText(rs.getString("owner_address"));
                tOwnerPin.setText(rs.getString("ownerpin"));
                tDOJ .setText(rs.getString("date_of_joining"));
                state.setSelectedItem(rs.getString("owner_state"));
                
                // RADIO BUTTON
                String food = rs.getString("food");
                if ("Yes".equalsIgnoreCase(food)) {
                    yes.setSelected(true);
                } else {
                    no.setSelected(true); 
                }
            }
              rs.close();
               ps.close();
               con.close();      
		}
		catch(Exception e) 
		{
			System.out.print(e);
		}	
	}

    	public void actionPerformed(ActionEvent e) 
    	{
    		if(e.getSource()==hostel_owner)
    		{
    			new owner();
    		}
    		 if (e.getSource() ==submit)
    	        {
    			 String hostelname= tHostelName.getText().trim();
    			 String dateofreg= tDateReg.getText().trim();
    			 String address=  tAddress.getText().trim();
    			 String city = (String) cityy.getSelectedItem();
    			 city=city.substring(city.indexOf(" ")).trim();
    			 String states = (String) stateBox.getSelectedItem();
    			 String pin=tPincode.getText().trim();
    			 String DRent= tDayRent.getText().trim();
    			 String MRent= tMonthlyRent.getText().trim();
    			 String food = yes.isSelected()?yes.getText():no.getText();
    			 
    			 
    			 String que="INSERT INTO hostel (hostel_name,address ,city_id ,day_rent ,monthly_rent,food ,date_of_reg ) VALUES ('" +
    					 hostelname + "', '" + address + "', '" + city + "', '" + DRent + "', '" + MRent + "','" + food + "','" + dateofreg + "')";
    					 
    				System.out.println(que);
    				modify(que);
    	            selectData();
    	            
    	         String  ownername= tOwner.getText().trim();
       			 String  mobile=  tMobile.getText().trim();
       			 String  aadhar=  tAadhar.getText().trim();
       			 String  owneraddress= tOwnerAddress .getText().trim();
       			 String  ownercity = (String) cityyy.getSelectedItem();
       			 ownercity=ownercity.substring(ownercity.indexOf(" ")).trim();
       			// String  ownerstate = (String) state.getSelectedItem();
       			 String  ownerpin=tOwnerPin.getText().trim();
       			 String  joindate= tDOJ.getText().trim();
       			 String  hostelid=getMaxHostelId();
       			 
       			//String que2="INSERT INTO hostel_owner ( aadhar_pk  , hostel_id  ,name  ,mobile, address  ,city_id , date_of_joining ,ownerpin ) VALUES ('" +
   					 //aadhar + "','" + hostelid + "', '" + ownername + "', '" + mobile + "', '" + owneraddress + "', '" + ownercity + "','" + joindate + "','" + ownerpin + "')";
       			//String que2="INSERT INTO hostel_owner ( hostel_id  ,name  ,mobile, aadhar_pk, address  , ownerpin, date_of_joining,city_id   ) VALUES ('" +
       				// ownername + "', '" + mobile + "', '" + aadhar + "', '" + owneraddress + "', '" + ownerpin + "','" + joindate + "','" + ownercity + "')";
       				 
   					 
   				//System.out.println(que2);
       			 //modify(que2);
   	            selectData();
   	            //selectOwnerData(hostelid);
	            //fillHostelDetails(hostelid);
    			 
    	        }
    			
        if (e.getSource() == reset) {
        	  tHostelName.setText("");
			tDateReg.setText("");
			 tAddress.setText("");
			cityy.getSelectedItem();
			 //city=city.substring(city.indexOf(" ")).trim();
			 stateBox.getSelectedItem();
			 tPincode.setText("");
			 tDayRent.setText("");
			  tMonthlyRent.setText("");
			  yes.setSelected(false);
			  no.setSelected(false);
			  
			  tOwner.setText("");
			  tMobile.setText("");
			  tAadhar.setText("");
			  tOwnerAddress .setText("");
    		  cityyy.getSelectedItem();
    
    		  state.getSelectedItem();
    		  tOwnerPin.setText("");
    		  tDOJ.setText("");
    			   
            //new hostel_Reg();
        }
        
        if (e.getSource()==update)
        {
       	 	 String hostelname= tHostelName.getText().trim();
			 String dateofreg= tDateReg.getText().trim();
			 String address=  tAddress.getText().trim();
			 String city = (String) cityy.getSelectedItem();
			 city=city.substring(city.indexOf(" ")).trim();
			 String pin=tPincode.getText().trim();
			 String DRent= tDayRent.getText().trim();
			 String MRent= tMonthlyRent.getText().trim();
			 String food = yes.isSelected()?yes.getText():no.getText();
			 
			 String hostel_id="0";
			 row=Jt1.getSelectedRow();
			 hostel_id=dtm.getValueAt(row , 0).toString();

			 
        	String upd = "UPDATE hostel SET hostel_name ='" + hostelname + "', address ='" + address + "', city_id=" + city + ", day_rent = " + DRent + ", monthly_rent = " + MRent + ", food ='" + food + "', date_of_reg='" + dateofreg +"' where  hostel_id ='" + hostel_id+"'";

			
			System.out.print(upd);
			modify(upd);
			//selectData();
			
			 String  ownername= tOwner.getText().trim();
  			 String  mobile=  tMobile.getText().trim();
  			 String  aadhar=  tAadhar.getText().trim();
  			 String  owneraddress= tOwnerAddress .getText().trim();
  			 String  ownercity = (String) cityyy.getSelectedItem();
  			 ownercity=ownercity.substring(ownercity.indexOf(" ")).trim();
  			//String  ownerstate = (String) state.getSelectedItem();
  			 String  ownerpin=tOwnerPin.getText().trim();
  			 String  joindate= tDOJ.getText().trim();
  			 
  			 hostel_id="0";
			 System.out.print("Selected Row "+row);
			 hostel_id=dtm.getValueAt(row , 0).toString();
  			 
			 String qry="";
			 System.out.println(oa);
			 System.out.println(aadhar);
			 
			 if(oa.equals(aadhar))
				 qry="UPDATE hostel_owner SET hostel_id='" + hostel_id + "', name='" + ownername + "', mobile='" + mobile + "', address='" + owneraddress + "', city_id='" + ownercity + "', date_of_joining='" + joindate + "', ownerpin='" + ownerpin + "' where aadhar_pk ='" +aadhar + "'";
			 else
				 qry ="INSERT INTO hostel_owner ( aadhar_pk  , hostel_id  ,name  ,mobile, address  ,city_id , date_of_joining ,ownerpin ) VALUES ('" +
	   					 aadhar + "','" + hostel_id + "', '" + ownername + "', '" + mobile + "', '" + owneraddress + "', '" + ownercity + "','" + joindate + "','" + ownerpin + "')";	 
			 System.out.println(qry);
  			 modify(qry);
			 selectData();
			 selectOwnerData(hostel_id);
	         //fillHostelDetails(hostel_id);
			                     
        }
        
       /* if (e.getSource()==delete)
        {
        	if(dtm2.getRowCount()>0)
        	{
        		//for(int i=0;i<dtm2.getRowCount();i++)
        		//{
        			String hostel_id=dtm.getValueAt(i, 0).toString();
        			//String query1="delete from hostel_owner where aadhar_pk='"+dtm2.getValueAt(i,0).toString()+"'";
        			String query1 = "DELETE FROM hostel_owner WHERE hostel_id = "+hostel_id;
        		    
        			modify(query1);
        		//}
        	}
        	int row=Jt1.getSelectedRow();
    		String hostel_id=dtm.getValueAt(row, 0).toString();
    		String query2="delete from hostel where hostel_id="+hostel_id;
    		modify(query2);
    		selectData();
    	}
    	*/
        if (e.getSource() == delete) {
            row = Jt1.getSelectedRow();
            if (row==-1) return;
            String hostel_id = dtm.getValueAt(row, 0).toString();
            if (dtm2.getRowCount() > 0) {
                for (int i = 0; i < dtm2.getRowCount(); i++) {
                    String query1 = "delete from hostel_owner where aadhar_pk='" +
                            dtm2.getValueAt(i, 0).toString() + "'";
                    modify(query1);
                }
            }
            String query2 = "delete from hostel where hostel_id=" + hostel_id;
            modify(query2);
            selectData();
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
    		selectData();
    	}
    	
//  
//
//    public static void main(String[] args) {
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            new hostel_Reg();
//        } catch (Exception e) {
//            System.out.println(e);
//        }
  // }
 }



