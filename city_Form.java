package hostel_pg;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.*;

public class city_Form extends Frame implements ActionListener {

    JLabel title, lCity, lState, lPincode,ID;
    JTextField tCity, tState, tPincode,txtid;
    JButton btnSubmit, btnReset,btnDelete,btnUpdate;

    JTable table;
    DefaultTableModel dtm;

    Connection con=null;
    Statement pst=null;
    ResultSet rs=null;
    
    String states[] = {"Uttarakhand","Uttar Pradesh","Delhi","Rajasthan","Punjab","Haryana","Maharashtra","Other"};
    JComboBox<String> state;

    module ob;
    
    city_Form() 
    {

        setTitle("City Registration Form");
        setSize(800, 800);
        setLayout(null);
        setLocationRelativeTo(null);
        
        

        title = new JLabel("CITY INFORMATION FORM");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(230, 40, 300, 40);
        
        
        ID=new JLabel("ID:");
        ID.setBounds(40,50,100,25);
        add(ID);
        txtid =new JTextField();
        txtid.setBounds(90,50,90,25);
        add(txtid);

        lCity = new JLabel("City:");
        lCity.setFont(new Font("Arial", Font.PLAIN, 18));
        lCity.setBounds(40, 90, 100, 30);

        lState = new JLabel("State:");
        lState.setFont(new Font("Arial", Font.PLAIN, 18));
        lState.setBounds(40, 140, 100, 30);



        lPincode = new JLabel("Pincode:");
        lPincode.setFont(new Font("Arial", Font.PLAIN, 18));
        lPincode.setBounds(40, 190, 100, 30);

        tCity = new JTextField();
        tCity.setFont(new Font("Arial", Font.PLAIN, 16));
        tCity.setBounds(140, 90, 180, 30);


        state = new JComboBox<>(states);
        state.setFont(new Font("Arial", Font.PLAIN, 16));
        state.setBounds(140, 140, 180, 30);

        tPincode = new JTextField();
        tPincode.setFont(new Font("Arial", Font.PLAIN, 16));
        tPincode.setBounds(140, 190, 180, 30);

        btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(60, 260, 100, 35);

        btnReset = new JButton("Reset");
        btnReset.setBounds(180, 260, 100, 35);

        btnSubmit.addActionListener(this);
        btnReset.addActionListener(this);
        
        btnDelete = new JButton("Delete");
        btnDelete.setBounds(60, 300, 100, 35);
        
        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(180, 300, 100, 35);
        
        btnDelete.addActionListener(this);
        btnUpdate.addActionListener(this);

        dtm = new DefaultTableModel();
        dtm.addColumn("City ID");
        dtm.addColumn("City Name");
        dtm.addColumn("State");
        dtm.addColumn("Pincode");

        table = new JTable(dtm);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(380, 80, 380, 340);


        add(title);
        add(lCity); add(tCity);
        add(lState); add(state);
        add(lPincode); add(tPincode);
        add(btnSubmit); add(btnReset);
        add(btnDelete);add(btnUpdate);
        add(sp);

        selectData();
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == btnSubmit)
        {
            String city_name = tCity.getText().trim();
            String statess = state.getSelectedItem().toString();
            String pincode = tPincode.getText().trim();
            
            String query="INSERT INTO city_master(city_name,state, pincode) VALUES ('" +
            		city_name + "', '" + statess+ "', '" + pincode +  "')";
			System.out.print(query);
			ob=new module();
			ob.modify(query);
            selectData();
        }
        
        if (e.getSource() == btnReset)
        {
        	
        	
        }
        if (e.getSource() == btnDelete)
        {
        	String del="delete from  city_master where  city_id="+txtid.getText();
    		System.out.println(del);
    		
    		ob=new module();
    		ob.modify(del);
    		selectData();
        	
        }
        
        
    }
    
    void selectData()
	{
    	String query="select * from city_master";
    	ob=new module();
    	ob.FillJTable(dtm,query);
	}
    
    public static void main(String[] args) {
        new city_Form();
    }
}
