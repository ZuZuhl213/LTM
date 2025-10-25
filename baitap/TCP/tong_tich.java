package baitap.TCP;

import java.io.*;
import java.net.*;
import java.util.*;

public class tong_tich {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2207);

        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());

        String msv = "B22DCVT205;KqJE1pFr";

        out.writeUTF(msv);
        out.flush();
        
        int a = in.readInt();
        int b = in.readInt();

        int sum = a + b;
        int product = a * b;

        out.writeInt(sum);
        out.writeInt(product);
        out.flush();

        in.close();
        out.close();
        socket.close();

    }
}
