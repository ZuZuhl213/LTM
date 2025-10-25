package baitap.TCP;

import java.io.*;
import java.net.*;
import java.util.*;

class Client {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2208);

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

        String msv = "B22DCVT205;yGW7bbUj";
        out.write(msv);
        out.newLine();
        out.flush();

        String s = in.readLine();
        System.out.println("Received from server: " + s);

        List<String> eduDomain =  new ArrayList<>();
        if(s != null && !s.isEmpty()) {
            String[] doamins = s.split(",\\s*");
            for(String domain : doamins) {
                if(domain.trim().endsWith(".edu")) {
                    eduDomain.add(domain.trim());
                }
            }
        }
        System.out.println("Educational domains: " + eduDomain);
        
        String result;
        if(eduDomain.isEmpty()) {
            result = "NOT FOUND";
        } else {
            result = String.join(", ", eduDomain);
        }

        out.write(result);
        out.newLine();
        out.flush();

        in.close();
        out.close();        socket.close();



    }
}

