//package bloodbank;
//
//import javax.swing.*;
//import javax.swing.table.DefaultTableModel;
//import java.awt.*;
//import java.sql.*;
//
//public class MainDashboard extends JFrame
//{
//    JTextField name, age, phone, search;
//    JComboBox<String> blood;
//    JTable table;
//    DefaultTableModel model;
//
//    public MainDashboard()
//    {
//        setTitle("Blood Bank System");
//        setSize(900,500);
//        setLocationRelativeTo(null);
//        setLayout(new BorderLayout());
//
//        // TOP PANEL (FORM)
//        JPanel top = new JPanel(new GridLayout(2,5,10,10));
//
//        name = new JTextField();
//        age = new JTextField();
//        phone = new JTextField();
//
//        String[] groups = {"A+","A-","B+","B-","O+","O-","AB+","AB-"};
//        blood = new JComboBox<>(groups);
//
//        JButton addBtn = new JButton("Add");
//
//        top.add(new JLabel("Name"));
//        top.add(new JLabel("Age"));
//        top.add(new JLabel("Blood"));
//        top.add(new JLabel("Phone"));
//        top.add(new JLabel(""));
//
//        top.add(name);
//        top.add(age);
//        top.add(blood);
//        top.add(phone);
//        top.add(addBtn);
//
//        add(top,BorderLayout.NORTH);
//
//        // TABLE
//        model = new DefaultTableModel();
//        table = new JTable(model);
//
//        model.addColumn("ID");
//        model.addColumn("Name");
//        model.addColumn("Age");
//        model.addColumn("Blood");
//        model.addColumn("Phone");
//        model.addColumn("Status");
//
//        add(new JScrollPane(table),BorderLayout.CENTER);
//
//        // BOTTOM PANEL
//        JPanel bottom = new JPanel();
//        JButton delete = new JButton("Delete");
//        JButton restore = new JButton("Restore");
//        JButton viewAll = new JButton("View All");
//        JButton refresh = new JButton("Refresh");
//        JButton viewDeleted = new JButton("Deleted");
//        JButton cardBtn = new JButton("Generate Card");
//        JButton healthBtn =new JButton("Health Advice");
//        JButton logout=new JButton("Logout");
//
//        search = new JTextField(10);
//        JButton searchBtn = new JButton("Search");
//
//        bottom.add(delete);
//        bottom.add(restore);
//        bottom.add(viewAll);
//        bottom.add(refresh);
//        bottom.add(viewDeleted);
//        bottom.add(new JLabel("Blood"));
//        bottom.add(search);
//        bottom.add(searchBtn);
//        bottom.add(cardBtn);
//        bottom.add(healthBtn);
//        add(bottom,BorderLayout.SOUTH);
//        
//        JPanel panal=new JPanel();
//        panal.add(logout);
//        add(panal,BorderLayout.WEST);
//
//        // ACTIONS
//        logout.addActionListener(e->
//        {
//        	  new java.io.File("login.txt").delete();
//        	  new Login().setVisible(true);
//        	  dispose();
//        });
//        addBtn.addActionListener(e -> addDonor());
//        delete.addActionListener(e -> deleteDonor());
//        restore.addActionListener(e -> restoreDonor());
//        viewAll.addActionListener(e-> loadAll());
//        refresh.addActionListener(e -> loadData());
//        viewDeleted.addActionListener(e ->loadDeleted());
//        searchBtn.addActionListener(e -> searchDonor());
//        cardBtn.addActionListener(e->
//        {
//        	 int row=table.getSelectedRow();
//        	 if(row==-1)
//        	 {
//        		 JOptionPane.showMessageDialog(this, "Select donor");
//        		 return;
//        	 }
//        	 String name=model.getValueAt(row,1).toString();
//        	 String blood=model.getValueAt(row, 3).toString();
//        	 String phone=model.getValueAt(row, 4).toString();
//        	 
//         DonorCard.generateCard(name, blood, phone);
//        });
//        healthBtn.addActionListener(e->
//        {
//        	     HealthAdvice.showAdvice();
//        });
//
//        loadData();
//        loadAll();
//    }
//
//    // ADD
//    private void addDonor()
//    {
//        try
//        {
//            int a = Integer.parseInt(age.getText());
//
//            if(a < 18)
//            {
//                JOptionPane.showMessageDialog(this,"18+ only");
//                return;
//            }
//
//            Connection con = DBConnection.getConnection();
//
//            String sql="INSERT INTO donor(name,age,blood_group,phone,status) VALUES(?,?,?,?,?)";
//            PreparedStatement pst = con.prepareStatement(sql);
//
//            pst.setString(1,name.getText());
//            pst.setInt(2,a);
//            pst.setString(3,blood.getSelectedItem().toString());
//            pst.setString(4,phone.getText());
//            pst.setString(5,"active");
//
//            pst.executeUpdate();
//
//            loadData();
//            loadAll();
//
//        }
//        catch(Exception e)
//        {
//            e.printStackTrace();
//        }
//    }
//
//    //LOAD ALL
//    private void loadAll()
//    {
//        model.setRowCount(0);
//
//        try
//        {
//            Connection con = DBConnection.getConnection();
//
//            ResultSet rs = con.createStatement()
//                    .executeQuery("SELECT * FROM donor");
//
//            while(rs.next())
//            {
//                model.addRow(new Object[]{
//                        rs.getInt("donor_id"),
//                        rs.getString("name"),
//                        rs.getInt("age"),
//                        rs.getString("blood_group"),
//                        rs.getString("phone"),
//                        rs.getString("status")
//                });
//            }
//        }
//        catch(Exception e)
//        {
//            e.printStackTrace();
//        }
//    }
//    
//    // LOAD
//    private void loadData()
//    {
//        model.setRowCount(0);
//
//        try
//        {
//            Connection con = DBConnection.getConnection();
//
//            ResultSet rs = con.createStatement()
//                    .executeQuery("SELECT * FROM donor WHERE status='active'");
//
//            while(rs.next())
//            {
//                model.addRow(new Object[]{
//                        rs.getInt("donor_id"),
//                        rs.getString("name"),
//                        rs.getInt("age"),
//                        rs.getString("blood_group"),
//                        rs.getString("phone")
//                });
//            }
//        }
//        catch(Exception e)
//        {
//            e.printStackTrace();
//        }
//    }
//
//    private void loadDeleted()
//    {
//        model.setRowCount(0);
//
//        try
//        {
//            Connection con = DBConnection.getConnection();
//
//            ResultSet rs = con.createStatement()
//                    .executeQuery("SELECT * FROM donor WHERE status='deleted'");
//
//            while(rs.next())
//            {
//                model.addRow(new Object[]{
//                        rs.getInt(1),
//                        rs.getString(2),
//                        rs.getInt(3),
//                        rs.getString(4),
//                        rs.getString(5),
//                        rs.getString(6)
//                });
//            }
//        }
//        catch(Exception e)
//        {
//            e.printStackTrace();
//        }
//    }
//    
//    // DELETE
//    private void deleteDonor()
//    {
//        int row = table.getSelectedRow();
//
//        if(row==-1)
//        {
//            JOptionPane.showMessageDialog(this,"Select row");
//            return;
//        }
//
//        try
//        {
//            int id = Integer.parseInt(model.getValueAt(row,0).toString());
//
//            Connection con = DBConnection.getConnection();
//
//            String sql="UPDATE donor SET status='deleted' WHERE donor_id=?";
//            PreparedStatement pst = con.prepareStatement(sql);
//            pst.setInt(1,id);
//
//            pst.executeUpdate();
//
//            loadData();
//            loadAll();
//        }
//        catch(Exception e)
//        {
//            e.printStackTrace();
//        }
//    }
//
//    // RESTORE
//    private void restoreDonor()
//    {
//    	   int row = table.getSelectedRow();
//    	   
//    	   if(row==-1)
//    	   {
//    		   JOptionPane.showMessageDialog(this,"Select row");
//    		   return;
//    	   }
//        try
//        {
//        	   int id=Integer.parseInt(model.getValueAt(row,0).toString());
//            Connection con = DBConnection.getConnection();
//
//            String sql="UPDATE donor SET status='active' WHERE donor_id=?";
//            PreparedStatement pst = con.prepareStatement(sql);
//            pst.setInt(1,id);
//
//            pst.executeUpdate();
//
//            loadData();
//            loadAll();
//
//            JOptionPane.showMessageDialog(this,"All Restored");
//        }
//        catch(Exception e)
//        {
//            e.printStackTrace();
//        }
//    }
//
//    // SEARCH
//    private void searchDonor()
//    {
//        model.setRowCount(0);
//
//        try
//        {
//            Connection con = DBConnection.getConnection();
//
//            String sql="SELECT * FROM donor WHERE blood_group=? AND status='active'";
//            PreparedStatement pst = con.prepareStatement(sql);
//
//            pst.setString(1,search.getText());
//
//            ResultSet rs = pst.executeQuery();
//
//            while(rs.next())
//            {
//                model.addRow(new Object[]{
//                        rs.getInt(1),
//                        rs.getString(2),
//                        rs.getInt(3),
//                        rs.getString(4),
//                        rs.getString(5),
//                        rs.getString(6),
//                        rs.getString(7)
//                });
//            }
//        }
//        catch(Exception e)
//        {
//            e.printStackTrace();
//        }
//    }
//
//    // MAIN
//    public static void main(String[] args)
//    {
//        new MainDashboard().setVisible(true);
//    }
//}






package bloodbank;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class MainDashboard extends JFrame
{
    JTextField name, age, search;
    JTextField phone;
    JComboBox<String> blood;
    JTable table;
    DefaultTableModel model;

    public MainDashboard()
    {
        setTitle("🩸 Blood Bank System");
        setSize(1000,600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ICON
        setIconImage(new ImageIcon("blood.png").getImage());

        // ========= TOP PANEL =========
        JPanel top = new JPanel(new GridLayout(2,5,10,10));
        top.setBackground(new Color(255,220,220));
        top.setBorder(BorderFactory.createTitledBorder("Add Donor"));

        name = new JTextField();
        age = new JTextField();
        phone = new JTextField();

        String[] groups = {"A+","A-","B+","B-","O+","O-","AB+","AB-"};
        blood = new JComboBox<>(groups);

        JButton addBtn = createButton("Add");

        top.add(new JLabel("Name"));
        top.add(new JLabel("Age"));
        top.add(new JLabel("Blood"));
        top.add(new JLabel("Phone"));
        top.add(new JLabel(""));

        top.add(name);
        top.add(age);
        top.add(blood);
        top.add(phone);
        top.add(addBtn);

        add(top,BorderLayout.NORTH);

        // ========= TABLE =========
        model = new DefaultTableModel();
        table = new JTable(model);

        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Age");
        model.addColumn("Blood");
        model.addColumn("Phone");
        model.addColumn("Status");

        table.setRowHeight(25);
        table.setBackground(Color.WHITE);

        add(new JScrollPane(table),BorderLayout.CENTER);

        // ========= BOTTOM PANEL =========
        JPanel bottom = new JPanel();
        bottom.setBackground(new Color(255,230,230));

        JButton delete = createButton("Delete");
        JButton restore = createButton("Restore");
        JButton viewAll = createButton("View All");
        JButton refresh = createButton("Refresh");
        JButton viewDeleted = createButton("Deleted");
        JButton cardBtn = createButton("Generate Card");
        
        search = new JTextField(10);
        JButton searchBtn = createButton("Search");
        
        JButton requestBtn = createButton("Request Blood");
        JButton contactBtn = createButton("WhatsApp");

        bottom.add(delete);
        bottom.add(restore);
        bottom.add(viewAll);
        bottom.add(refresh);
        bottom.add(viewDeleted);
        bottom.add(new JLabel("Blood"));
        bottom.add(search);
        bottom.add(searchBtn);
        bottom.add(cardBtn);
        bottom.add(requestBtn); // 👈 add here
        bottom.add(contactBtn);
        

        add(bottom,BorderLayout.SOUTH);

        // ========= SIDE PANEL =========
        JPanel side = new JPanel();
        side.setBackground(new Color(200,0,0));
        side.setLayout(new GridLayout(5,1,10,10));

        JLabel title = new JLabel("🩸 MENU",JLabel.CENTER);
        title.setForeground(Color.WHITE);

        JButton logout = createButton("Logout");
        JButton healthBtn = createButton("Health");


        side.add(title);
        side.add(new JLabel());
        side.add(logout);
        side.add(healthBtn);

        add(side,BorderLayout.WEST);

        // ========= ACTIONS =========
        logout.addActionListener(e ->
        {
            new java.io.File("login.txt").delete();
            new Login().setVisible(true);
            dispose();
        });

        addBtn.addActionListener(e -> addDonor());
        delete.addActionListener(e -> deleteDonor());
        restore.addActionListener(e -> restoreDonor());
        viewAll.addActionListener(e -> loadAll());
        refresh.addActionListener(e -> loadData());
        viewDeleted.addActionListener(e -> loadDeleted());
        searchBtn.addActionListener(e -> searchDonor());

        cardBtn.addActionListener(e ->
        {
            int row = table.getSelectedRow();
            if(row == -1)
            {
                JOptionPane.showMessageDialog(this,"Select donor");
                return;
            }

            String name = model.getValueAt(row,1).toString();
            String blood = model.getValueAt(row,3).toString();
            String phone = model.getValueAt(row,4).toString();

            DonorCard.generateCard(name,blood,phone);
            
            String msg =
                    "🩸 Hello " + name + ",%0A%0A" +
                    "Your Donor Card is generated successfully.%0A" +
                    "Please check donor_cards folder.%0A%0A" +

                    "📌 Health Tips:%0A" +
                    "✔ Drink water%0A" +
                    "✔ Eat healthy food%0A" +
                    "✔ Take proper rest%0A%0A" +

                    "❤️ Thank You";

            WhatsAppSender.send(phone,msg);
        });

        requestBtn.addActionListener(e ->
        {
            int row = table.getSelectedRow();

            if(row == -1)
            {
                JOptionPane.showMessageDialog(this,"Select donor first");
                return;
            }

            String blood = model.getValueAt(row,3).toString();
            
            String donorPhone =model.getValueAt(row, 4).toString();

            new BloodRequest(blood,donorPhone).setVisible(true);
        });
        
        contactBtn.addActionListener(e ->
        {
            int row = table.getSelectedRow();

            if(row == -1)
            {
                JOptionPane.showMessageDialog(this,"Select donor");
                return;
            }

            String donorName = model.getValueAt(row,1).toString();

            String phone = model.getValueAt(row,4).toString();

            String msg =
                    "🩸 Hello " + donorName + ",%0A%0A" +
                    "Blood Bank needs your support.%0A%0A" +

                    "📌 Health Advice:%0A" +
                    "✔ Drink plenty of water%0A" +
                    "✔ Eat iron rich food%0A" +
                    "✔ Take proper rest%0A" +
                    "✔ Avoid alcohol before donation%0A%0A" +

                    "❤️ Thank You For Being A Donor";

            WhatsAppSender.send(phone,msg);
        });
        
        healthBtn.addActionListener(e -> HealthAdvice.showAdvice());
        

        System.out.println("Dashboard Started"); 
        loadData();
    }

    // BUTTON DESIGN
    private JButton createButton(String text)
    {
        JButton btn = new JButton(text);
        btn.setBackground(new Color(220,20,60));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        return btn;
    }

    // ===== DATABASE METHODS SAME =====

    private void addDonor()
    {
        String sql = "INSERT INTO donor(name,age,blood_group,phone,status) VALUES(?,?,?,?,?)";

        try
        {
            int a = Integer.parseInt(age.getText());

            if(a < 18)
            {
                JOptionPane.showMessageDialog(this,"18+ only");
                return;
            }

            try(
                    Connection con = DBConnection.getConnection();
                    PreparedStatement pst = con.prepareStatement(sql)
            )
            {
                pst.setString(1,name.getText());
                pst.setInt(2,a);
                pst.setString(3,blood.getSelectedItem().toString());
                pst.setString(4,phone.getText());
                pst.setString(5,"active");

                pst.executeUpdate();

                JOptionPane.showMessageDialog(this,"Donor Added");

                loadData();
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    
    private void loadAll()
    {
        model.setRowCount(0);

        try
        {
            Connection con = DBConnection.getConnection();
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM donor");

            while(rs.next())
            {
                model.addRow(new Object[]{
                        rs.getInt("donor_id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("blood_group"),
                        rs.getString("phone"),
                        rs.getString("status")
                });
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    private void loadData()
    {
        model.setRowCount(0);

        String sql = "SELECT * FROM donor WHERE status='active'";

        try(
                Connection con = DBConnection.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)
        )
        {
            while(rs.next())
            {
                model.addRow(new Object[]{
                        rs.getInt("donor_id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("blood_group"),
                        rs.getString("phone"),
                        rs.getString("status")
                });
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    
    private void loadDeleted()
    {
        model.setRowCount(0);

        try
        {
            Connection con = DBConnection.getConnection();
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM donor WHERE status='deleted'");

            while(rs.next())
            {
                model.addRow(new Object[]{
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getInt(3),
                        rs.getString(4),
                        rs.getString(5),
                        rs.getString(6)
                });
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    private void deleteDonor()
    {
        int row = table.getSelectedRow();

        if(row == -1)
        {
            JOptionPane.showMessageDialog(this,"Select row");
            return;
        }

        try
        {
            int id = Integer.parseInt(model.getValueAt(row,0).toString());

            Connection con = DBConnection.getConnection();

            String sql="UPDATE donor SET status='deleted' WHERE donor_id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1,id);

            pst.executeUpdate();

            loadData();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    private void restoreDonor()
    {
        int row = table.getSelectedRow();

        if(row == -1)
        {
            JOptionPane.showMessageDialog(this,"Select row");
            return;
        }

        try
        {
            int id = Integer.parseInt(model.getValueAt(row,0).toString());

            Connection con = DBConnection.getConnection();

            String sql="UPDATE donor SET status='active' WHERE donor_id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1,id);

            pst.executeUpdate();

            loadData();
            //loadAll();

        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    private void searchDonor()
    {
        model.setRowCount(0);

        try
        {
            Connection con = DBConnection.getConnection();

            String sql="SELECT * FROM donor WHERE blood_group=? AND status='active'";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1,search.getText());

            ResultSet rs = pst.executeQuery();

            while(rs.next())
            {
                model.addRow(new Object[]{
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getInt(3),
                        rs.getString(4),
                        rs.getString(5),
                        rs.getString(6)
                });
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    public static void main(String[] args)
    {
        new MainDashboard().setVisible(true);
    }
}
