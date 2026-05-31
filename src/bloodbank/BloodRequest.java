//package bloodbank;
//
//import javax.swing.*;
//import java.awt.*;
//import java.awt.event.*;
//import java.sql.*;
//
//public class BloodRequest extends JFrame
//{
//    JTextField blood,units;
//
//    public BloodRequest()
//    {
//        setTitle("Blood Request");
//        setSize(300,200);
//        setLayout(new GridLayout(3,2));
//
//        blood = new JTextField();
//        units = new JTextField();
//
//        JButton send = new JButton("Send");
//
//        add(new JLabel("Blood"));
//        add(blood);
//
//        add(new JLabel("Units"));
//        add(units);
//
//        add(send);
//
//        send.addActionListener(e -> sendRequest());
//    }
//
//    private void sendRequest()
//    {
//        try
//        {
//            Connection con = DBConnection.getConnection();
//
//            String sql="INSERT INTO blood_request(blood_group,units) VALUES(?,?)";
//            PreparedStatement pst = con.prepareStatement(sql);
//
//            pst.setString(1,blood.getText());
//            pst.setInt(2,Integer.parseInt(units.getText()));
//
//            pst.executeUpdate();
//
//            JOptionPane.showMessageDialog(this,"Request Sent");
//
//        }
//        catch(Exception e)
//        {
//            e.printStackTrace();
//        }
//    }    
//}



package bloodbank;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.net.URLEncoder;

public class BloodRequest extends JFrame
{
    JTextField blood, units;
    JTable table;
    DefaultTableModel model;
    
    String donorPhone;

    public BloodRequest(String bloodGroup, String phone)
    {
      	this.donorPhone=phone;
      	
        setTitle("🩸 Blood Request System");
        setSize(700,400);
        setLocationRelativeTo(null);

        // ===== TABS =====
        JTabbedPane tabs = new JTabbedPane();

        // ===== REQUEST PANEL =====
        JPanel requestPanel = new JPanel(new GridLayout(4,2,10,10));
        requestPanel.setBackground(new Color(255,230,230));
        requestPanel.setBorder(BorderFactory.createTitledBorder("Request Blood"));

        blood = new JTextField(bloodGroup);
        blood.setEditable(false);

        units = new JTextField();

        JButton send = new JButton("Send Request");
        send.setBackground(Color.RED);
        send.setForeground(Color.WHITE);

        requestPanel.add(new JLabel("Blood Group"));
        requestPanel.add(blood);

        requestPanel.add(new JLabel("Units"));
        requestPanel.add(units);

        requestPanel.add(new JLabel(""));
        requestPanel.add(send);

        // ===== HISTORY PANEL =====
        JPanel historyPanel = new JPanel(new BorderLayout());
        historyPanel.setBackground(new Color(255,220,220));

        model = new DefaultTableModel();
        table = new JTable(model);

        model.addColumn("ID");
        model.addColumn("Blood");
        model.addColumn("Units");
        model.addColumn("Date");

        historyPanel.add(new JScrollPane(table),BorderLayout.CENTER);

        JButton refresh = new JButton("Refresh");
        refresh.setBackground(Color.RED);
        refresh.setForeground(Color.WHITE);

        historyPanel.add(refresh,BorderLayout.SOUTH);

        // ===== ADD TABS =====
        tabs.add("Request Blood", requestPanel);
        tabs.add("History", historyPanel);

        add(tabs);

        // ===== ACTIONS =====
        send.addActionListener(e -> sendRequest());
        refresh.addActionListener(e -> loadData());

        loadData();
    }

    private void sendRequest()
    {
        Connection con = null;
        PreparedStatement pst = null;

        try
        {
            String unitText = units.getText().trim();

            if(unitText.isEmpty())
            {
                JOptionPane.showMessageDialog(this,"Enter units");
                return;
            }

            int unitValue = Integer.parseInt(unitText);

            con = DBConnection.getConnection();

            String sql="INSERT INTO blood_request(blood_group,units_needed) VALUES(?,?)";
            pst = con.prepareStatement(sql);

            pst.setString(1,blood.getText());
            pst.setInt(2,unitValue);

            pst.executeUpdate();

            String msg = String.format(
                    "🩸 Blood Request Alert\n\n"
                  + "Blood Group Needed: "+blood.getText()+"\n"
                  + "Units Needed: "+unitValue+"\n\n"
                  + "Please contact Blood Bank if available.\n\n"
                  + "❤️ Thank You",
                    blood.getText(),
                    unitValue
            );

            WhatsAppSender.send(donorPhone,msg);
            
            JOptionPane.showMessageDialog(this,"✅ Request Sent");
            dispose();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        finally
        {
            try {
                if(pst != null) pst.close();
                if(con != null) con.close();
            } catch(Exception ex){}
        }
    }

    private void loadData()
    {
        model.setRowCount(0);

        try
        {
            Connection con = DBConnection.getConnection();

            ResultSet rs = con.createStatement()
                    .executeQuery("SELECT * FROM blood_request");

            while(rs.next())
            {
                model.addRow(new Object[]{
                        rs.getInt("request_id"),
                        rs.getString("blood_group"),
                        rs.getInt("units_needed"),
                        rs.getString("request_date")
                });
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}