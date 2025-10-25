package baitap.TCP;
  
import java.util.*;
import java.net.*;
import java.io.*;

public class ud8efuC {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("203.162.10.109",2206);

        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();

        String msv = "B22DCVT205;2ud8efuC";
        
        out.write(msv.getBytes());
        out.flush();

        byte[] buffer = new byte[2048];
        int bytesread = in.read(buffer);
        String s = new String(buffer, 0, bytesread).trim();
        int n = Integer.parseInt(s);

        List<Integer> list = new ArrayList<>();
        list.add(n);
        while (n != 1 ) {
            if(n % 2 == 0) {
                n = n/2;
            }
            else
                n = n*3 + 1;
            list.add(n);
        }

        StringBuilder res = new StringBuilder();
        for(int i = 0; i < list.size(); i++) {
            res.append(list.get(i));
            if(i < list.size() - 1)
                res.append(" ");
        }

        res.append("; ").append(list.size());
        String result = res.toString();
        System.out.println(result);;
        out.write(result.getBytes());
        out.flush();
        
        in.close();
        out.close();
        socket.close();
    }
}
