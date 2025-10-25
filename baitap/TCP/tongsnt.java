package baitap.TCP;

import java.io.*;
import java.net.*;

public class tongsnt {
    public static int snt(int a) {
        if(a < 2) return 0;
        for(int i = 2; i <= Math.sqrt(a); i++) {
            if (a%i == 0) return 0;
        }
        return 1;
        
    }
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2206);
        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        String msv = "B22DCVT205;uos6r9Lo";

        out.write(msv.getBytes());
        out.flush();

        byte[] buffer = new byte[4096];
        int bytesRead = in.read(buffer);
        String s = new String(buffer, 0, bytesRead).trim();

        String[] a = s.split(",");

        








    }
}
