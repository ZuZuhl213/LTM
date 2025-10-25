package TCP;

import java.net.*;
import java.io.*;
import java.util.*;


public class KVtMJSaP {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2209);

        ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
        ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

        String msv ="B22DCVT205;KVtMJSaP";
        out.writeObject(msv);
        out.flush();

        Object obj = in.readObject();
        if(obj instanceof Laptop) {
            Laptop laptop = (Laptop) obj;
            String[] parts = laptop.getName().trim().split("\\s+");
            
            String temp = parts[0];
            parts[0] = parts[parts.length -1 ];
            parts[parts.length - 1] = temp;

            String rev = String.join(" ", parts);

            String quan = String.valueOf(laptop.getQuantity());
            String qRev = new StringBuilder(quan).reverse().toString();

            int resQ = Integer.parseInt(qRev);

            laptop.setName(rev.toString());
            laptop.setQuantity(resQ);

            System.out.print(laptop);



            out.writeObject(laptop);
            out.flush();

            in.close();
            out.close();
            socket.close();
        }
    }
}
