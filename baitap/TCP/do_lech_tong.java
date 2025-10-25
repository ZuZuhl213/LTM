package baitap.TCP;

import java.io.*;
import java.net.*;
import java.util.*;

public class do_lech_tong {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("203.162.10.109", 2206);

        InputStream in = socket.getInputStream();
        OutputStream out = socket.getOutputStream();


        String msv = "B22DCVT205;bpkY7jtT";
        out.write((msv ).getBytes());  
        out.flush();

     
        byte[] buffer = new byte[8192]; 
        int bytesRead = in.read(buffer);
        // String s = new String(buffer, 0, bytesRead).trim();
        String s = "3,7,2,5,8,1";
        System.out.println("Received from server: " + s);

        String[] a = s.split(",");
        long[] b = new long[a.length];
        
        // Tính tổng tất cả các phần tử
        long total = 0;
        for (int i = 0; i < a.length; i++) {
            b[i] = Long.parseLong(a[i].trim());
            total += b[i];
        }

        // c. Tìm vị trí có độ lệch nhỏ nhất
        long min_diff = Long.MAX_VALUE;
        long leftsum = 0;
        int best_index = -1;
        long leftAtBest = 0, rightAtBest = 0;

        for (int i = 0; i < b.length; i++) {
            leftsum += b[i];
            long rightsum = total - leftsum;
            long diff = Math.abs(leftsum - rightsum);

            if (diff < min_diff || (diff == min_diff && i + 1 > best_index)) {
                min_diff = diff;
                best_index = i + 1;  // 1-based index
                leftAtBest = leftsum;
                rightAtBest = rightsum;
            }
        }

        // d. Tạo kết quả
        String res = best_index + "," + leftAtBest + "," + rightAtBest + "," + min_diff;
        System.out.println("Result: " + res);

        // e. Gửi kết quả về server
        out.write(res.getBytes());  // thêm newline
        out.flush();

        // f. Đóng kết nối
        out.close();
        in.close();
        socket.close();
    }
}
