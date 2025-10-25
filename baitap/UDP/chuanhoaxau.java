package baitap.UDP;
import java.io.*;
import java.net.*;
import java.util.*;

public class chuanhoaxau {
    public static String chuanhoa(String s) {
        if(s == null || s.trim().isEmpty()) return s;
        s = s.trim().toLowerCase();
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress address = InetAddress.getByName("203.162.10.109");
        int port = 2208;

        String msv = ";B22DCVT205;A5lAweHi";

        DatagramPacket gui = new DatagramPacket(msv.getBytes(), msv.length(), address, port);
        socket.send(gui);

        byte[] buffer = new byte[1024];
        DatagramPacket nhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(nhan);

        String s1 = new String(nhan.getData());
        System.err.println(s1);
        
        String[] parts = s1.split(";");
        String part1 = parts[0];
        String part2 = parts[1];

        String[] words = part2.split("\\s+");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            result.append(chuanhoa(word)).append(" ");
        }

        String res = part1 + ";" + result.toString().trim();
        System.out.println("Kết quả: " + res);

        DatagramPacket gui2 = new DatagramPacket(res.getBytes(), res.length(), address, port);
        socket.send(gui2);

        
    }
}
