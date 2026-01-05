package baitap.THIHK;

import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.net.Socket;

public class chuyendoi {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2207);

        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());

        String msv = "B22DCVT205;riP0osD0";
        out.writeUTF(msv);
        out.flush();

        int a = in.readInt();

        String binary = Integer.toBinaryString(a);
        String hex = Integer.toHexString(a).toUpperCase();

        String res = binary + ";" + hex;

        out.writeUTF(res);
        out.flush();

        in.close();
        out.close();
        socket.close();

    }
}
