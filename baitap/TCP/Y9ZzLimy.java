package baitap.TCP;

import java.net.*;
import java.util.*;
import java.io.*;

public class Y9ZzLimy {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2208);
        
        BufferedReader in = new BufferedReader( new InputStreamReader(socket.getInputStream()));
        BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

        String msv = "B22DCVT205;Y9ZzLimy";
        out.write(msv);
        out.newLine();
        out.flush();

        String s = in.readLine();
        Map<Character, Integer> freq = new LinkedHashMap<>();
        for( char c : s.toCharArray()) {
            if(Character.isLetterOrDigit(c))
                freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        StringBuilder res = new StringBuilder();
        for(Map.Entry<Character, Integer> e : freq.entrySet()) {
            if( e.getValue() > 1) {
                res.append(e.getKey()).append(":").append(e.getValue()).append(",");
            }
        }

        String result = res.toString();

        out.write(result);
        out.newLine();
        out.flush();

        in.close();
        out.close();
        socket.close();
    }
}
