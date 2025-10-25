package baitap.TCP;
import java.io.*;
import java.net.*;
import java.util.*;

public class tong_gan_tb {
    public static void main(String[] arg) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2206);

        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();


        String msv = "B22DCVT205;WB4P0OKz";

        out.write(msv.getBytes());
        out.flush();

        byte[] buffer = new byte[4096];
        int bytesRead = in.read(buffer);
        String s = new String(buffer, 0, bytesRead).trim();
        System.out.println("Received from server: " + s);

        String[] a = s.split(",");
        int[] b = new int[a.length];
        int sum = 0;
        for(int i = 0; i < a.length; i++) {
            b[i] = Integer.parseInt(a[i]);
            sum += b[i];
        }

        double avg = (double) sum / s.split(",").length;
        double target = avg * 2;
        System.out.println(target);

        int num1 = b[0], num2 = b[1];
        double best_diff = Math.abs(b[0] + b[1] - target);
        for(int i = 0; i < b.length; i++) {
            for(int j = i + 1; j < b.length; j++) {
                double min_diff = Math.abs(b[i] + b[j] - target);
                if(min_diff < best_diff) {
                    best_diff = min_diff;
                    num1 = b[i];
                    num2 = b[j];
                }
                
            }
        }

        String res = num1 + "," + num2;

        out.write(res.getBytes());
        out.flush();


        
        in.close();
        out.close();
        socket.close();
        

    
    
    
    }
}
