package RMI;

import java.rmi.*;
import java.rmi.registry.*;

public class rCCX4xXf {
    // Hàm chuyển byte[] -> hex String
    public static String toHexString(byte[] data) {
        StringBuilder sb = new StringBuilder();
        for (byte b : data) {
            sb.append(String.format("%02x", b)); // 2 chữ số hex, ví dụ 0x0A -> "0a"
        }
        return sb.toString();
    }

    // Hàm chuyển hex String -> byte[]
    public static byte[] fromHexString(String hex) {
        int len = hex.length();
        byte[] data = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            data[i / 2] = (byte) Integer.parseInt(hex.substring(i, i + 2), 16);
        }
        return data;
    }

    public static void main(String[] args) throws Exception {
        // a. Kết nối đến RMI Server
        Registry rg = LocateRegistry.getRegistry("203.162.10.109", 1099);
        ByteService sv = (ByteService) rg.lookup("RMIByteService");

        String msv = "B22DCVT205";
        String qcode = "rCCX4xXf";

        // b. Nhận dữ liệu nhị phân
        byte[] data = sv.requestData(msv, qcode);
        System.out.println("Received " + data.length + " bytes from server.");
        System.out.println("Original text: " + new String(data));

        // c. Chuyển sang chuỗi hex
        String hex = toHexString(data);
        System.out.println("Hex string: " + hex);

        // d. Chuyển lại chuỗi hex về byte[]
        byte[] hexBytes = hex.getBytes(); // chú ý: server yêu cầu gửi mảng byte của chuỗi hex

        // e. Gửi lại về server
        sv.submitData(msv, qcode, hexBytes);
        System.out.println("Data submitted successfully!");
    }
}
