//package bloodbank; 
//
//import com.itextpdf.text.*; 
//import com.itextpdf.text.pdf.*; 
//import com.google.zxing.*; 
//import javax.swing.*; 
////import java.awt.*; 
//import com.google.zxing.common.BitMatrix; 
//import com.google.zxing.client.j2se.MatrixToImageWriter; 
//import java.io.FileOutputStream; 
//import java.nio.file.FileSystems; 
//import java.nio.file.Path; 
//import java.awt.image.BufferedImage;
//
//public class DonorCard 
//{
//	public DonorCard() 
//	{ 
//		// getContentPane().setBankground(new Color(255,240,240));
//		
//	} 
//	public static void generateCard(String name, String blood, String phone) 
//	{
//		try 
//		{
//			Document doc = new Document(); 
//			PdfWriter.getInstance(doc,new FileOutputStream("DonorCard.pdf")); 
//			doc.open();
//			doc.add(new Paragraph("BLOOD DONOR CARD")); doc.add(new Paragraph("--------------------------")); 
//			doc.add(new Paragraph("Name: "+name)); 
//			doc.add(new Paragraph("Blood Group: "+blood)); 
//			doc.add(new Paragraph("Phone: "+phone)); 
//			// QR Code data 
//			String data = name + " | " + blood + " | " + phone; 
//			BitMatrix matrix = new MultiFormatWriter() .encode(data, BarcodeFormat.QR_CODE,200,200); 
//			BufferedImage img = MatrixToImageWriter.toBufferedImage(matrix); 
//			Image qr = Image.getInstance(img,null); 
//			doc.add(qr); 
//			doc.close(); 
//			JOptionPane.showMessageDialog(null,"Card Generated (PDF)"); 
//		}
//		catch(Exception e) 
//		{
//			e.printStackTrace(); 	
//		}
//	}
//}

package bloodbank;
import java.awt.Desktop;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import com.google.zxing.*;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.client.j2se.MatrixToImageWriter;

import javax.swing.*;
import java.io.FileOutputStream;
import java.awt.image.BufferedImage;

public class DonorCard
{
    public static void generateCard(String name, String blood, String phone)
    {
        try
        {
//            String path = System.getProperty("user.home") + "/Desktop/DonorCard_" + name + ".pdf";
        	String folderPath = "donor_cards";

        	java.io.File folder = new java.io.File(folderPath);

        	if(!folder.exists())
        	{
        	    folder.mkdir();
        	}

        	String path = folderPath + "/DonorCard_" + name + ".pdf";

            // ===== A4 PAGE =====
            Document doc = new Document(PageSize.A4);
            PdfWriter writer = PdfWriter.getInstance(doc, new FileOutputStream(path));
            doc.open();

            PdfContentByte cb = writer.getDirectContent();

            // ===== CARD POSITION =====
            float x = 150;
            float y = 400;
            float width = 300;
            float height = 180;

            // ===== CARD BACKGROUND =====
            cb.setColorFill(new BaseColor(255, 245, 245));
            cb.rectangle(x, y, width, height);
            cb.fill();

            // ===== BORDER =====
            cb.setColorStroke(BaseColor.RED);
            cb.setLineWidth(2);
            cb.rectangle(x, y, width, height);
            cb.stroke();

            // ===== TEXT =====
            ColumnText ct = new ColumnText(cb);

            Font titleFont = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD, BaseColor.RED);
            Font textFont = new Font(Font.FontFamily.HELVETICA, 11, Font.BOLD, BaseColor.BLACK);

            Phrase content = new Phrase();
            content.add(new Chunk("BLOOD DONOR CARD\n\n", titleFont));
            content.add(new Chunk("Name: " + name + "\n", textFont));
            content.add(new Chunk("Blood Group: " + blood + "\n", textFont));
            content.add(new Chunk("Phone: " + phone + "\n", textFont));

            // 👉 Left side space (QR साठी जागा ठेवली)
            ct.setSimpleColumn(content,
                    x + 15, y + 20,
                    x + width - 110, y + height - 20,
                    15, Element.ALIGN_LEFT);

            ct.go();

            // ===== QR CODE =====
            String data = name + " | " + blood + " | " + phone;

            BitMatrix matrix = new MultiFormatWriter()
                    .encode(data, BarcodeFormat.QR_CODE, 120, 120);

            BufferedImage img = MatrixToImageWriter.toBufferedImage(matrix);

            Image qr = Image.getInstance(img, null);

            // 👉 size fix
            qr.scaleToFit(80, 80);

            // 👉 RIGHT SIDE POSITION
            qr.setAbsolutePosition(x + width - 90, y + 40);

            // 👉 IMPORTANT (correct method)
            PdfContentByte canvas = writer.getDirectContent();
            canvas.addImage(qr);

            doc.close();
            
            Desktop.getDesktop().open(new java.io.File(path));

            JOptionPane.showMessageDialog(null,
                    "✅ Card Generated Successfully!\nCheck Desktop");

        }
        catch(Exception e)
        {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,"Error generating card");
        }
    }
}