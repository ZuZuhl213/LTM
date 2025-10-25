package baitap.TCP;

import java.io.*;
import java.net.*;

public class doichieu_dobienthien {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2207);
        DataInputStream in = new DataInputStream(socket.getInputStream());
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());

        String msv = "B22DCVT205;9xIeZiuK";
        out.writeUTF(msv);
        out.flush();

        System.out.println("Đã gửi: " + msv);

        String s = in.readUTF();
        System.out.println("Nhận từ server: " + s);

        String[] parts = s.split(",");
        int[] a = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            a[i] = Integer.parseInt(parts[i].trim());
        }
        
        int prevSign = 0; // dấu của hiệu trước
        int count = 0;
        int tong_bien_thien = 0;

        for (int i = 0; i < a.length - 1; i++) {
            int hieu = a[i + 1] - a[i];
            tong_bien_thien += Math.abs(hieu);

            int sign = Integer.compare(hieu, 0); // trả về -1, 0 hoặc 1
            if (sign == 0) continue; // bằng nhau thì bỏ qua

            if (prevSign != 0 && sign != prevSign) {                count++;
            }
            prevSign = sign;
        }
        System.out.println( count + " " + tong_bien_thien);

        out.writeInt(count);
        out.writeInt(tong_bien_thien);

        out.close();
        in.close();
        socket.close();
            
    }

}
