package hostel_pg;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.*;

public class Registration extends JFrame implements ActionListener {

    JLabel title, ID, Name, Age, Gender, Occupation, Aadhar, Mobile, Email, Address, City, extra;
    JTextField txtid, txtName, txtAge, txtAadhar, txtMobile, txtEmail, txtAddress, eextra;
    JRadioButton rbMale, rbFemale;
    ButtonGroup bgGender;
    JTable Jt1;
    DefaultTableModel dtm;
    JComboBox<String> occ, city;
    JButton Insertbtn, updatebtn, deletebtn;

    String oc[] = {"Student", "Employ", "Business", "Doctor", "Other Services"};
    module ob;

    public Registration() {

        setTitle("Tenant Information Form");
        setSize(1000, 700);
        setLayout(null);
        getContentPane().setBackground(new Color(204,255,204));

        title = new JLabel("TENANT INFORMATION FORM");
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setBounds(200, 20, 400, 40);
        add(title);
        ID = new JLabel("ID:");
        ID.setBounds(40,50,100,25);
        add(ID);
        txtid = new JTextField();
        txtid.setBounds(90,50,90,25);
        add(txtid);
        Name = new JLabel("Name:");
        Name.setBounds(40, 90, 100, 30);
        add(Name);
        txtName = new JTextField();
        txtName.setBounds(120, 90, 200, 30);
        add(txtName);
        Age = new JLabel("Age:");
        Age.setBounds(40, 140, 100, 30);
        add(Age);

        txtAge = new JTextField();
        txtAge.setBounds(120, 140, 200, 30);
        add(txtAge);

        Gender = new JLabel("Gender:");
        Gender.setBounds(40, 190, 100, 30);
        add(Gender);

        rbMale = new JRadioButton("Male");
        rbFemale = new JRadioButton("Female");

        rbMale.setBounds(120, 190, 80, 30);
        rbFemale.setBounds(200, 190, 80, 30);

        add(rbMale);
        add(rbFemale);

        bgGender = new ButtonGroup();
        bgGender.add(rbMale);
        bgGender.add(rbFemale);

        Occupation = new JLabel("Occupation:");
        Occupation.setBounds(40, 240, 100, 30);
        add(Occupation);

        occ = new JComboBox<>(oc);
        occ.setBounds(120, 240, 200, 30);
        add(occ);

        Aadhar = new JLabel("Aadhar No:");
        Aadhar.setBounds(40, 290, 100, 30);
        add(Aadhar);

        txtAadhar = new JTextField();
        txtAadhar.setBounds(120, 290, 200, 30);
        add(txtAadhar);

        Address = new JLabel("Address:");
        Address.setBounds(40, 340, 100, 30);
        add(Address);

        txtAddress = new JTextField();
        txtAddress.setBounds(120, 340, 200, 30);
        add(txtAddress);

        City = new JLabel("City:");
        City.setBounds(40, 390, 100, 30);
        add(City);

        ob = new module();
        city = new JComboBox<>(ob.getCities());
        city.setBounds(120, 390, 200, 30);
        add(city);

        Mobile = new JLabel("Mobile:");
        Mobile.setBounds(40,440,100,30);
        add(Mobile);

        txtMobile = new JTextField();
        txtMobile.setBounds(120, 440, 200, 30);
        add(txtMobile);

        Email = new JLabel("Email:");
        Email.setBounds(40,490,100,30);
        add(Email);

        txtEmail = new JTextField();
        txtEmail.setBounds(120, 490, 200, 30);
        add(txtEmail);

        Insertbtn = new JButton("Insert");
        updatebtn = new JButton("Update");
        deletebtn = new JButton("Delete");

        Insertbtn.setBounds(50, 540, 100, 30);
        updatebtn.setBounds(160, 540, 100, 30);
        deletebtn.setBounds(280, 540, 100, 30);

        add(Insertbtn);
        add(updatebtn);
        add(deletebtn);

        Insertbtn.addActionListener(this);
        updatebtn.addActionListener(this);
        deletebtn.addActionListener(this);
        
        extra = new JLabel("Filter:");
        extra.setBounds(600, 50, 100, 30);
        add(extra);

        eextra = new JTextField();
        eextra.setBounds(670, 50, 200, 30);
        add(eextra);

        // Live typing filter
        eextra.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                selectData(eextra.getText());
            }
        });

        dtm = new DefaultTableModel();
        dtm.addColumn("ID");
        dtm.addColumn("Name");
        dtm.addColumn("Age");
        dtm.addColumn("Gender");
        dtm.addColumn("Occupation");
        dtm.addColumn("Aadhar");
        dtm.addColumn("Address");
        dtm.addColumn("city");
        dtm.addColumn("Mobile");
        dtm.addColumn("Email");

        Jt1 = new JTable(dtm);
        JScrollPane sp = new JScrollPane(Jt1);
        sp.setBounds(400, 90, 550, 400);
        add(sp);

        Jt1.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = Jt1.getSelectedRow();
                
                txtid.setText(dtm.getValueAt(row, 0).toString());
                txtName.setText(dtm.getValueAt(row, 1).toString());
                txtAge.setText(dtm.getValueAt(row, 2).toString());

                String gender = dtm.getValueAt(row, 3).toString();
                if (gender.equals("Male")) rbMale.setSelected(true);
                else rbFemale.setSelected(true);

                occ.setSelectedItem(dtm.getValueAt(row, 4).toString());
                txtAadhar.setText(dtm.getValueAt(row, 5).toString());
                txtAddress.setText(dtm.getValueAt(row, 6).toString());
                city.setSelectedItem(dtm.getValueAt(row,7).toString());
                txtMobile.setText(dtm.getValueAt(row, 8).toString());
                txtEmail.setText(dtm.getValueAt(row, 9).toString()); 
                
            
        }
    	});
        
   

        addWindowListener(new WindowAdapter() {
        	public void windowClosing(WindowEvent we) {
        		new user_personal();
        	}
        });
        

        selectData();
        setVisible(true);
    }

    public void selectData() {
        dtm.setRowCount(0);
        //String query = "SELECT id,name,age,gender,occupation,aadhar,address,city_id ,mobile,email city_master.city_name FROM tenant JOIN city_master ON tenant.city_id = city_master.city_id";
        String query = "SELECT tenant.id, tenant.name, tenant.age, tenant.gender, tenant.occupation, tenant.aadhar, tenant.address, city_master.city_name, tenant.mobile, tenant.email, city_master.city_name FROM tenant JOIN city_master ON tenant.city_id = city_master.city_id";


        System.out.println(query);
        ob = new module();
        ob.FillJTable(dtm, query);
    }
    public void selectData(String val) {

        if(val.trim().isEmpty()) {
            selectData();
            return;
        }

        dtm.setRowCount(0);

        String query = "SELECT id,name,age,gender,occupation,aadhar,address,city_id,mobile,email FROM tenant " +
        		"JOIN city_master ON tenant.city_id = city_master.city_id" +
                "WHERE name LIKE '" + val + "%' " +
                "OR age LIKE '" + val + "%' " +
                "OR gender LIKE '" + val + "%' " +
                "OR occupation LIKE '" + val + "%' " +
                "OR aadhar LIKE '" + val + "%'"+
                "OR address LIKE '" + val + "%'"+
                "OR city_id LIKE'"  +val + "%'"+
                "OR mobile LIKE '" + val + "%' " +
                "OR email LIKE '" + val + "%' ";
                

        System.out.println(query);
        ob = new module();
        ob.FillJTable(dtm, query);   
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String gender = rbMale.isSelected() ? "Male" : "Female";

        if (e.getSource() == Insertbtn) {

        	String cityname=city.getSelectedItem().toString();
        	String cityid=cityname.substring(cityname.lastIndexOf("-")+1);
        	//System.out.print("city index "+cityid);
            
        	
        	String query = "INSERT INTO tenant(name,age,gender,occupation,aadhar,address,mobile,email,city_id) VALUES('" +
                    txtName.getText() + "','" + txtAge.getText() + "','" + gender + "','" +
                    occ.getSelectedItem() + "','" + txtAadhar.getText() + "','" +
                    txtAddress.getText() + "','" + txtMobile.getText() + "','" +
                    txtEmail.getText() + "','"+cityid+"')";

            ob = new module();
            ob.modify(query);
            selectData();
            
        }

        if (e.getSource() == updatebtn) {

            String query = "UPDATE tenant SET name='" + txtName.getText() +
                    "', age=" + txtAge.getText() +
                    ", gender='" + gender +
                    "', occupation='" + occ.getSelectedItem() +
                    "', aadhar='" + txtAadhar.getText() +
                    "', mobile='" + txtMobile.getText() +
                    "', email='" + txtEmail.getText() +
                    "', address='" + txtAddress.getText() +
                    "' WHERE id=" + txtid.getText();

            ob = new module();
            ob.modify(query);
            selectData();
        }

        if (e.getSource() == deletebtn) {

            String query = "DELETE FROM tenant WHERE id=" + txtid.getText();
            ob = new module();
            ob.modify(query);
            selectData();
        }
    }

//    public static void main(String[] args) {
//        new Registration();
//    }
}