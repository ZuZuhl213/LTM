package baitap.TCP;

import java.io.*;
import java.net.*;
import java.util.*;
public class chuoi_tang_dan {
    public static void main(String args[]) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2206);

        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        String msv = "B22DCVT205;limvBfrv";
        out.write(msv.getBytes());
        out.flush();

        byte[] buffer = new byte[1024];
        int bytesRead = in.read(buffer);
        String s =  new String(buffer, 0 , bytesRead).trim();

        // System.out.println(s);

        String[] parts = s.split(",");
        int[] a = new int[parts.length];

        for(int i = 0; i < parts.length; i++) {
            a[i] = Integer.parseInt(parts[i]);
        }

        System.out.println(Arrays.toString(a));


        List<Integer> list = new ArrayList<>() ;

        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < list.size(); i++){
            sb.append(list.get(i));
            if(i < list.size() - 1) sb.append(",");
        }
        
        String res = sb.toString() + ";" + list.size();
        System.out.println(res);

        out.write(res.getBytes());
        out.flush();

        out.close();
        in.close();
        socket.close();
    }
}
