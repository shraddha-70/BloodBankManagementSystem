//package bloodbank;
//
//import javax.swing.*;
//import bloodbank.MainDashboard;
//
//import java.awt.*;
//import java.awt.event.*;
//import java.io.File;
//import java.io.FileWriter;
//
//public class Login extends JFrame
//{
//    JTextField mobile, aadhaar, otpField;
//    String generatedOTP;
//
//    public Login()
//    {
//        setTitle("Login");
//        setSize(350,250);
//        getContentPane().setBackground(new Color(240,248,255));
//        setLocationRelativeTo(null);
//        setLayout(new GridLayout(6,2));
//        
//        // Fields
//        mobile = new JTextField();
//        aadhaar = new JTextField();
//        otpField = new JTextField();
//
//        // Radio Buttons
//        JRadioButton mobOption = new JRadioButton("Mobile");
//        JRadioButton aadhaarOption = new JRadioButton("Aadhaar");
//
//        ButtonGroup bg = new ButtonGroup();
//        bg.add(mobOption);
//        bg.add(aadhaarOption);
//
//        mobOption.setSelected(true);
//
//        JButton sendOTP = new JButton("Send OTP");
//        JButton login = new JButton("Login");
//
//        // Add UI
//        add(new JLabel("Select Login Type"));
//        add(new JLabel(""));
//
//        add(mobOption);
//        add(aadhaarOption);
//
//        add(new JLabel("Mobile No"));
//        add(mobile);
//
//        add(new JLabel("Aadhaar No"));
//        add(aadhaar);
//
//        add(new JLabel("Enter OTP"));
//        add(otpField);
//
//        add(sendOTP);
//        add(login);
//
//        // SEND OTP
//        sendOTP.addActionListener(e ->
//        {
//            if(mobOption.isSelected())
//            {
//                String mob = mobile.getText();
//
//                if(mob.length()!=10 || !mob.matches("[0-9]+"))
//                {
//                    JOptionPane.showMessageDialog(this,"Enter valid 10 digit mobile number");
//                    return;
//                }
//            }
//            else
//            {
//                String ad = aadhaar.getText();
//
//                if(ad.length()!=12 || !ad.matches("[0-9]+"))
//                {
//                    JOptionPane.showMessageDialog(this,"Enter valid 12 digit Aadhaar number");
//                    return;
//                }
//            }
//
//            generatedOTP = OTPGenerator.generateOTP();
//            JOptionPane.showMessageDialog(this,"OTP: "+generatedOTP);
//        });
//        
//        // LOGIN
//        login.addActionListener(e ->
//        {
////        	  String user=username.getText();
////        	  String pass=password.getText();
//           if(otpField.getText().equals(generatedOTP))
//        //	if(user.equals("admin")&& pass.equals("123"))
//            {
//            	try
//            	{
//            		File f=new File("login.txt");
////            		f.write("loggedin");
////            		f.close();
//            		f.createNewFile();
//            	}
//            	catch(Exception ex)
//            	{
//            		ex.printStackTrace();
//            	}
//                new MainDashboard().setVisible(true);
//                dispose();
//            }
//            else
//            {
//                JOptionPane.showMessageDialog(this,"Wrong OTP");
//            }
//        });
//    }
//
//    public static void main(String[] args)
//    {
//        try
//        {
//            File f = new File("login.txt");
//
//            if(f.exists())
//            {
//                new MainDashboard().setVisible(true);
//            }
//            else
//            {
//                new Login().setVisible(true);
//            }
//        }
//        catch(Exception e)
//        {
//            e.printStackTrace();
//        }
//    }
//}


package bloodbank;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class Login extends JFrame
{
    JTextField inputField, otpField;
    JRadioButton mobileOption, aadhaarOption;
    String generatedOTP = "";

    public Login()
    {
        setTitle("🩸 Blood Bank Login");
        setSize(450,550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // ===== BACKGROUND PANEL =====
        JPanel bg = new JPanel()
        {
            protected void paintComponent(Graphics g)
            {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;

                GradientPaint gp = new GradientPaint(
                        0,0,new Color(255,102,102),
                        0,getHeight(),new Color(153,0,0));

                g2.setPaint(gp);
                g2.fillRect(0,0,getWidth(),getHeight());
            }
        };

        bg.setLayout(new GridBagLayout());
        add(bg);

        // ===== CARD PANEL =====
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(320,380));
        card.setBackground(Color.WHITE);
        card.setLayout(null);
        card.setBorder(BorderFactory.createLineBorder(Color.RED,2));

        // ===== TITLE =====
        JLabel title = new JLabel("Blood Bank Login", JLabel.CENTER);
        title.setBounds(20,20,280,30);
        title.setFont(new Font("Arial",Font.BOLD,20));
        title.setForeground(Color.RED);

        // ===== RADIO BUTTONS =====
        mobileOption = new JRadioButton("Mobile");
        aadhaarOption = new JRadioButton("Aadhaar");

        mobileOption.setBounds(50,60,100,25);
        aadhaarOption.setBounds(170,60,100,25);

        ButtonGroup group = new ButtonGroup();
        group.add(mobileOption);
        group.add(aadhaarOption);

        mobileOption.setSelected(true);

        // ===== INPUT FIELD =====
        inputField = new JTextField();
        inputField.setBounds(40,100,240,35);
        inputField.setBorder(BorderFactory.createTitledBorder("Enter Number"));

        // ===== OTP FIELD =====
        otpField = new JTextField();
        otpField.setBounds(40,150,240,35);
        otpField.setBorder(BorderFactory.createTitledBorder("Enter OTP"));

        // ===== BUTTONS =====
        JButton sendOTP = new JButton("Send OTP");
        sendOTP.setBounds(40,200,240,35);

        sendOTP.setBackground(new Color(255,0,0));
        sendOTP.setForeground(Color.WHITE);

        JButton login = new JButton("Login");
        login.setBounds(40,250,240,40);

        login.setBackground(new Color(200,0,0));
        login.setForeground(Color.WHITE);

        // Hover Effect
        login.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                login.setBackground(new Color(255,51,51));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                login.setBackground(new Color(200,0,0));
            }
        });

        // ===== ADD COMPONENTS =====
        card.add(title);
        card.add(mobileOption);
        card.add(aadhaarOption);
        card.add(inputField);
        card.add(otpField);
        card.add(sendOTP);
        card.add(login);

        bg.add(card);

        // ===== SEND OTP =====
        sendOTP.addActionListener(e ->
        {
            String input = inputField.getText().trim();

            if(input.isEmpty())
            {
                JOptionPane.showMessageDialog(this,"Enter Mobile or Aadhaar");
                return;
            }

            if(mobileOption.isSelected())
            {
                if(!(input.length()==10 && input.matches("[0-9]+")))
                {
                    JOptionPane.showMessageDialog(this,"Invalid Mobile Number");
                    return;
                }
            }

            if(aadhaarOption.isSelected())
            {
                if(!(input.length()==12 && input.matches("[0-9]+")))
                {
                    JOptionPane.showMessageDialog(this,"Invalid Aadhaar Number");
                    return;
                }
            }

            generatedOTP = OTPGenerator.generateOTP();

            JOptionPane.showMessageDialog(this,
                    "Your OTP is: " + generatedOTP);
        });

        // ===== LOGIN =====
        login.addActionListener(e ->
        {
            if(otpField.getText().equals(generatedOTP))
            {
                loginSuccess();
            }
            else
            {
                JOptionPane.showMessageDialog(this,"Wrong OTP");
            }
        });
    }

    // ===== SUCCESS =====
    private void loginSuccess()
    {
        try
        {
            new File("login.txt").createNewFile();
        }
        catch(Exception e){}

        JOptionPane.showMessageDialog(this,"Login Successful");

        JOptionPane.showMessageDialog(this,"Opening Dashboard");

        new MainDashboard().setVisible(true);
        dispose();
    }

    public static void main(String[] args)
    {
        File f = new File("login.txt");

        if(f.exists())
        {
            new MainDashboard().setVisible(true);
        }
        else
        {
            new Login().setVisible(true);
        }
    }
}