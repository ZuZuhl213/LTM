package baitap.TCP;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.nio.Buffer;
import java.util.ArrayList;
import java.util.List;

public class LKBTTdO {
    public static void main(String args[]) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2208);

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

        String msv = "B22DCVt205;1LKBTTdO";

        out.write(msv);
        out.newLine();
        out.flush();

        String s = in.readLine().trim();

        List<String> res = new ArrayList<>();
        String[] domains = s.split(",");

        for(String domain : domains) {
            domain = domain.trim();
            if(domain.endsWith(".edu"))
                res.add(domain);
        }

        String result = String.join(", ", res);
        System.out.println("Result: " + result);

        out.write(result);
        out.newLine();
        out.flush();

        out.close();
        in.close();
        socket.close();
    }    
}
