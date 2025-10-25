package baitap.TCP;

import java.io.*;
import java.net.*;
import java.util.*;

public class sap_xep {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2208);

        BufferedReader in = new BufferedReader ( new InputStreamReader(socket.getInputStream()));
        BufferedWriter out = new BufferedWriter ( new OutputStreamWriter(socket.getOutputStream()));

        String msv = "B22DCVT205;lIF6k1dY";
        out.write(msv);
        out.newLine();
        out.flush();

        String s = in.readLine();
        System.out.println("Received from server: " + s);

        String[] words = s.trim().split("\\s+");
        List<String> List = Arrays.asList(words);
        List.sort(Comparator.comparingInt(String::length));

        String res = String.join(", ", List);

        out.write(res);
        out.newLine();
        out.flush();
    }
    
}
