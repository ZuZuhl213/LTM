package baitap.TCP;

import java.net.*;
import java.io.*;

public class ut9pkpJj {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2207);

        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());

        String msv = "B22DCVT205;ut9pkpJj";

        out.writeUTF(msv);
        out.flush();

        int n = in.readInt();

        String binary = Integer.toBinaryString(n);

        out.writeUTF(binary);
        out.flush();

        in.close();
        out.close();
        socket.close();
        
    }

}
