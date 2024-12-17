package utils;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public  class CommUtils {
    public static void sendMessage(String message){
        Socket s = null;
        try{
            s = new Socket("127.0.0.1", 10000);
            OutputStream os = s.getOutputStream();
            os.write(message.getBytes(StandardCharsets.UTF_8));
            os.close();
        }catch (
                IOException e){
            e.printStackTrace();
        }
    }

}
