package hostel_pg;

import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

import javax.swing.*;


public class Stay extends JFrame implements ActionListener{
	JLabel title, Room, Tenent, DIn,DOut,Days,PMode,TNo,Date,payment,request;
    JTextField tRoom, tTenent, tDIn,tDOut,tDays,tTNo,tDate,trequest;
    JButton submit,reset;
    String roomId;
    JComboBox<String> tPMode;
   String mode[]={"GooglePay","Phone Pay","Paytm"};
	
	public Stay(String id,String s1) 
	{
		 setTitle("Stay Related Info");
	        setSize(600, 600);
	        setLayout(null); 
	        setLocationRelativeTo(null);
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        getContentPane().setBackground(Color.cyan);

	      
	        
	        Room = new JLabel("Room ID:");
	        Room.setBounds(40, 30, 100, 30);
	        add(Room);
	        tRoom = new JTextField(id);
	        tRoom.setEnabled(false);
	        tRoom.setBounds(150, 30, 180, 30);
	        add(tRoom);

	        Tenent = new JLabel("Tenant User:");
	        Tenent.setBounds(40, 70, 100, 30);
	        add(Tenent);
	        tTenent = new JTextField(s1);
	        tTenent.setEnabled(false);
	        tTenent.setBounds(150, 70, 180, 30);
	        add(tTenent);

	        DIn = new JLabel("Date IN:");
	        DIn.setBounds(40, 110, 100, 30);
	        add(DIn);
	        tDIn = new JTextField();
	        tDIn.setBounds(150, 110, 180, 30);
	        add(tDIn);

	        DOut = new JLabel("Date OUT:");
	        DOut.setBounds(40, 150, 100, 30);
	        add(DOut);
	        tDOut = new JTextField();
	        tDOut.setBounds(150, 150, 180, 30);
	        add(tDOut);

	        Days = new JLabel("Days:");
	        Days.setBounds(40, 190, 100, 30);
	        add(Days);
	        tDays = new JTextField();
	        tDays.setBounds(150, 190, 180, 30);
	        add(tDays);

	       
	        payment = new JLabel("PAYMENT INFO");
	        payment.setFont(new Font("Arial", Font.BOLD, 14));
	        payment.setBounds(40, 240, 200, 30);
	        add(payment);

	        PMode = new JLabel("Payment Mode:");
	        PMode.setBounds(40, 280, 100, 30);
	        add(PMode);
	        tPMode = new JComboBox<>(mode);
	        tPMode.setBounds(150, 280, 180, 30);
	        add(tPMode);

	        TNo = new JLabel("Trans ID:");
	        TNo.setBounds(40, 320, 100, 30);
	        add(TNo);
	        tTNo = new JTextField();
	        tTNo.setBounds(150, 320, 180, 30);
	        add(tTNo);

	        Date = new JLabel("Payment Date:");
	        Date.setBounds(40, 360, 100, 30);
	        add(Date);
	        tDate = new JTextField();
	        tDate.setBounds(150, 360, 180, 30);
	        add(tDate);
	        
	       
	        
	        
	        
	        submit=new JButton("Submit");
	        submit.setBounds(180, 400, 90, 30);
	        
	        submit.addActionListener(this);
	        add(submit);
	        
	        reset=new JButton("Reset");
	        reset.setBounds(260,400,90,30);
	        add(reset);
	        reset.addActionListener(this);
	        
	        setVisible(true);
        
        
        
	}
	
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==submit)
		{
			String Room= tRoom.getText();
			String Tenent= tTenent.getText();
			String dateIn = tDIn .getText();
			String dateOut = tDOut .getText();
			String days = tDays .getText();
			String Mode = (String) tPMode .getSelectedItem();
			String trans = tTNo .getText();
			String date = tDate .getText();
			//String Request= trequest.getText();
			
			String query = "INSERT INTO Booking_info (Room_id, Tenent_user, DateIn, DateOut, Days, Pmode, Trans_ID, Payment_Date,status) " +
				               "VALUES ('" + Room + "', '" + Tenent + "', '" + dateIn + "', '" + dateOut + "', " +
				               "'" + days + "', '" + Mode + "', '" + trans + "', '" + date + "','Pending')";
			
			System.out.println(query);
			modify(query);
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
		

}
