package bloodbank;

import java.awt.Desktop;
import java.net.URI;
import java.net.URLEncoder;

public class WhatsAppSender
{
    public static void send(String phone, String message)
    {
        try
        {
            String encodedMessage =
                    URLEncoder.encode(message, "UTF-8");

            String url =
                    "https://wa.me/91" + phone +
                    "?text=" + encodedMessage;

            Desktop.getDesktop().browse(new URI(url));
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}