package RMI;

import java.rmi.*;
import java.util.*;
import java.rmi.registry.*;

public class dF9JroRx {
    public static void main(String[] args) throws Exception {
        Registry rg = LocateRegistry.getRegistry("203.162.10.109", 1099);
        ByteService sv = (ByteService) rg.lookup("RMIByteService");
    
        String msv = "B22DCVT205";
        String qcode = "dF9JroRx";

        byte[] data = sv.requestData(msv, qcode);

        // Xử lý dữ liệu
        System.out.println("Received: " + data.length + " bytes");

        System.out.println("Original text: " + new String(data));

        int n = data.length;
        byte[] encoded = new byte[n];
        for (int i = 0; i < n; i++) {
            encoded[i] = (byte) ((data[i] + n) %256);
        }

        System.out.println("Encoded text: " + new String(encoded));

        sv.submitData(msv, qcode, encoded);

    }
}
