package hostel_pg;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class owner extends JFrame implements ActionListener {
	// ===================== FORM LABELS =====================
    JLabel lOwner, lMobile, lAadhar, lOwnerAddress;
    JLabel lOwnerCity, lOwnerState, lOwnerPin, lDOJ;
    
 // ===================== TEXT FIELDS =====================
    JTextField tDayRent, tMonthlyRent, tOwner, tMobile, tAadhar;
    JTextField tOwnerAddress, tOwnerPin, tDOJ;
    
    // ===================== COMBO BOXES =====================
  //  String states[] = {"Uttarakhand","Uttar Pradesh","Delhi","Rajasthan","Punjab","Haryana","Maharashtra","Other"};

    //String cities[] = {"Dehradun","Haridwar","Delhi","Jaipur","Chandigarh","Mumbai","Other"};
    JComboBox<String>  cityyy, state;
    JButton Submit,Cancel;
    
    



public  owner() 
{
	
    // =============== OWNER DETAILS ==================
	
	lDOJ = new JLabel("Join Date:");
    lDOJ.setBounds(40, 50, 100, 30);
    add(lDOJ);

    tDOJ = new JTextField();
    tDOJ.setBounds(150, 50, 150, 30);
    add(tDOJ);
	
    lOwner = new JLabel("Owner Name:");
    lOwner.setBounds(40, 80, 100, 30);
    add(lOwner);

    tOwner = new JTextField();
    tOwner.setBounds(150, 80, 150, 30);
    add(tOwner);

    lMobile = new JLabel("Mobile:");
    lMobile.setBounds(40, 120, 100, 30);
    add(lMobile);

    tMobile = new JTextField();
    tMobile.setBounds(150, 120, 150, 30);
    add(tMobile);

    lAadhar = new JLabel("Aadhar:");
    lAadhar.setBounds(40, 160, 100, 30);
    add(lAadhar);

    tAadhar = new JTextField();
    tAadhar.setBounds(150, 160, 150, 30);
    add(tAadhar);

    lOwnerAddress = new JLabel("Owner Address:");
    lOwnerAddress.setBounds(40, 200, 120, 30);
    add(lOwnerAddress);

    tOwnerAddress = new JTextField();
    tOwnerAddress.setBounds(150, 200, 150, 30);
    add(tOwnerAddress);

    lOwnerCity = new JLabel("Owner City:");
    lOwnerCity.setBounds(40, 240, 100, 30);
    add(lOwnerCity);

    cityyy = new JComboBox<>(getCities());
    cityyy.setBounds(150, 240, 150, 30);
    add(cityyy);

    
    lOwnerPin = new JLabel("Owner Pin:");
    lOwnerPin.setBounds(40, 280, 100, 30);
   // add(lOwnerPin);

    tOwnerPin = new JTextField();
    tOwnerPin.setBounds(150, 280, 140, 30);
   // add(tOwnerPin);

    
    lOwnerState = new JLabel("Owner State:");
    lOwnerState.setBounds(40, 280, 100, 30);
    add(lOwnerState);

    state = new JComboBox<>(getStates());
   state.setBounds(150, 280, 150, 30);
    add(state);
    
    Submit=new JButton("Submit");
    Submit.setBounds(140, 350, 90, 30);
    
    Submit.addActionListener(this);
    add(Submit);
    
    Cancel=new JButton("Cancel");
    Cancel.setBounds(250,350,90,30);
    add(Cancel);
    Cancel.addActionListener(this);
    
    setSize(550, 520);
    setLayout(null);
    setVisible(true);

	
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

String[] getCities() {
    ArrayList<String> list = new ArrayList<>();
    try (Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg","root","12345678");
         Statement s = c.createStatement();
         ResultSet r = s.executeQuery("SELECT city_id, city_name FROM city_master")) {
        while (r.next()) list.add(r.getString(2)+" "+r.getString(1));
    } catch (Exception e) {
    }
    return list.toArray(new String[0]);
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



public void actionPerformed(ActionEvent e) 
{
	 if (e.getSource() ==Submit)
        {
		 
            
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
			 
			String que="INSERT INTO hostel_owner (hostel_id ,name  ,mobile, aadhar_pk, address  , ownerpin, date_of_joining,city_id   ) VALUES ('" + hostelid + "','"+
				 ownername + "', '" + mobile + "', '" + aadhar + "', '" + owneraddress + "', '" + ownerpin + "','" + joindate + "','" + ownercity + "')";
				 
			System.out.println(que);
			modify(que);
			
			setVisible(true);
			
		 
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

	public static void main(String[] args) 
	{
// TODO Auto-generated method stub
		new owner();

	}

}
