//package bloodbank;
//
//import javax.swing.*;
//import java.awt.*;
//
//public class HealthAdvice extends JFrame
//{
//    public static void showAdvice()
//    {
//        String msg=
//                "🩸 BLOOD DONATION HEALTH ADVICE\n\n"+
//                "1. Drink plenty of water before donation\n"+
//                "2. Eat healthy food (Iron rich)\n"+
//                "3. Avoid alcohol before donation\n"+
//                "4. Take proper rest\n"+
//                "5. Minimum age must be 18\n"+
//                "6. Hemoglobin should be normal\n"+
//                "7. After donation take juice/snacks\n"+
//                "8. Do not donate if sick\n"+
//                "9. Donate blood every 3 months\n";
//        
//        
//        JOptionPane.showMessageDialog(null, msg,"Health Advice",JOptionPane.INFORMATION_MESSAGE);
//    }
//}


package bloodbank;

import javax.swing.*;
import java.awt.*;

public class HealthAdvice extends JFrame
{
    public HealthAdvice()
    {
        setTitle("🩺 Health Advice");
        setSize(500,400);
        setLocationRelativeTo(null);

        // ===== BACKGROUND =====
        JPanel bg = new JPanel()
        {
            protected void paintComponent(Graphics g)
            {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;

                GradientPaint gp = new GradientPaint(
                        0,0,new Color(255,140,140),
                        0,getHeight(),new Color(180,0,0));

                g2.setPaint(gp);
                g2.fillRect(0,0,getWidth(),getHeight());
            }
        };

        bg.setLayout(new GridBagLayout());
        add(bg);

        // ===== CARD =====
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(380,300));
        card.setBackground(Color.WHITE);
        card.setLayout(new BorderLayout());
        card.setBorder(BorderFactory.createLineBorder(Color.RED,2));

        // ===== TITLE =====
        JLabel title = new JLabel("🩸 Blood Donation Tips",JLabel.CENTER);
        title.setFont(new Font("Arial",Font.BOLD,18));
        title.setForeground(Color.RED);

        // ===== TEXT AREA =====
        JTextArea tips = new JTextArea();
        tips.setEditable(false);
        tips.setFont(new Font("Arial",Font.PLAIN,14));
        tips.setBackground(Color.WHITE);

        tips.setText(
                "1. Drink plenty of water before donation\n\n"+
                "2. Eat healthy iron-rich food\n\n"+
                "3. Avoid alcohol before donation\n\n"+
                "4. Take proper rest\n\n"+
                "5. Minimum age must be 18\n\n"+
                "6. Hemoglobin should be normal\n\n"+
                "7. After donation take juice/snacks\n\n"+
                "8. Do not donate if sick\n\n"+
                "9. Donate blood every 3 months"
        );

        tips.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        // ===== BUTTON =====
        JButton close = new JButton("Close");
        close.setBackground(Color.RED);
        close.setForeground(Color.WHITE);

        close.addActionListener(e -> dispose());

        // ===== ADD =====
        card.add(title,BorderLayout.NORTH);
        card.add(new JScrollPane(tips),BorderLayout.CENTER);
        card.add(close,BorderLayout.SOUTH);

        bg.add(card);
    }

    // 👉 STATIC CALL METHOD
    public static void showAdvice()
    {
        new HealthAdvice().setVisible(true);
    }
}