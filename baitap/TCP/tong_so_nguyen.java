package baitap.TCP;

import java.util.*;
import java.io.*;
import java.net.*;


public class tong_so_nguyen {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2206);

        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        String msv = "B22DCVT205;T4Dk0leR";
        out.write(msv.getBytes());
        out.flush();

        byte[] buffer = new byte[4096];
        int bytesRead = in.read(buffer);
        String s = new String(buffer, 0 , bytesRead).trim();
        System.out.println("Received from server: " + s);

        String[] a = s.split("\\|");
        int sum = 0;
        for(String num : a) {
            sum += Integer.parseInt(num);
        }

        String res = String.valueOf(sum);
        out.write(res.getBytes());
        out.flush();

        in.close();
        out.close();
        socket.close();
    }
}
