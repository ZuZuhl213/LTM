// Le Huy Hoang - B22DCVT205
package TCP;

import TCP.Product;
import java.io.*;
import java.net.*;

public class giam_gia {
    public static void main(String[] args) {
        String host = "203.162.10.109";
        int port = 2209;

        try (Socket socket = new Socket(host, port);
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {
                
            // a. Gửi chuỗi MSSV;qCode
            String code = "B22DCVT205;tYDL1l83";
            out.writeObject(code);
            out.flush();
            System.out.println("Đã gửi: " + code);

            // b. Nhận đối tượng Product từ server
            Object obj = in.readObject();
            if (obj instanceof Product) {
                Product p = (Product) obj;
                System.out.println("Nhận từ server: " + p);

                // c. Tính discount = tổng chữ số phần nguyên của price
                int discount  = 0;
                int b = (int) p.getPrice();
                while(b > 0) {
                    discount += b%10;
                    b /= 10;
                }

                p.setDiscount(discount);
                System.out.println("Sản phẩm sau khi tính discount: " + p);
                // d. Gửi lại đối tượng Product đã cập nhật cho server
                out.writeObject(p);
                out.flush();
            }

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}