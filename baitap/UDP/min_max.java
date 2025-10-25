package baitap.UDP;

import java.io.*;
import java.net.*;
import java.util.*;

public class min_max {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress add = InetAddress.getByName("203.162.10.109");
        int port = 2207;

        String msv = ";B22DCVT205;UHaIvZSh";

        DatagramPacket gui = new DatagramPacket(msv.getBytes(), msv.length(),add, port);
        socket.send(gui);

        byte[] buffer = new byte[2048];
        DatagramPacket nhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(nhan);

        String s = new String(buffer);
        String[] parts = s.split(";");
        String part1 = parts[0];
        String part2 = parts[1];

        String[] nums = part2.split(",");
        List<Integer> a = new ArrayList<>();
        for(String num : nums) {
            a.add(Integer.parseInt(num.trim()));
        }

        int min = Collections.min(a);
        int max = Collections.max(a);

        String res = part1 + ";" + max + ',' + min;

        DatagramPacket gui2 = new DatagramPacket(res.getBytes(), res.length(), add, port);
        socket.send(gui2);

        socket.close();

    }
}