package hostel_pg;
import java.sql.*;
import java.util.*;
import javax.swing.table.*;

public class module {

	Connection con=null;
	Statement st=null;
	ResultSet rs=null;
	
	public void modify(String query)
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg","root","12345678");
			System.out.println("Databas connected ");
			st=con.createStatement();
			st.executeUpdate(query);
			System.out.println("Operation SuccessFull ");
			con.close();
			st.close();
		}
		catch(Exception e) 
		{
			System.out.print(e);
		}	
	}
	
	public void FillJTable(DefaultTableModel dtm,String Query)
	{
		dtm.setNumRows(0);
		int cc=dtm.getColumnCount();
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg","root","12345678");
			System.out.println("Database connected ");
			st=con.createStatement();
			rs=st.executeQuery(Query);
			while(rs.next())
			{
				String data[]=new String[cc];
				for(int i=0;i<data.length;i++)
					data[i]=rs.getString(i+1);
				
				dtm.addRow(data);
			}
			con.close();
			st.close();
			rs=null;
		}
		
		catch(Exception e) 
		{
			System.out.print(e);
		}	
	}
	
	String [] getCities()
	{
		ArrayList<String> list=new ArrayList<String>();
		list.add("Select City");
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/hostelpg","root","12345678");
			System.out.println("Databas connected ");
			st=con.createStatement();
			rs=st.executeQuery("select * from city_master");
			
			while(rs.next())
			{
				String cityid=rs.getString("city_id");
				String cityname=rs.getString("city_name");
				String state=rs.getString("state");
				list.add(cityname+"-"+state+"-"+cityid);
			}
			con.close();
			st.close();
		}
		catch(Exception e) 
		{
			System.out.print(e);
		}	
		
		return list.toArray(new String[0]);
	}
	
}
