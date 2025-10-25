package baitap.UDP;
import java.io.*;
import java.net.*;
import java.util.Arrays;
public class sapxeptudien {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress add = InetAddress.getByName("203.162.10.109");
        int port = 2208;

        String msv = ";B22DCVT205;scZi4RtZ";

        DatagramPacket gui = new DatagramPacket(msv.getBytes(), msv.length(), add, port);
        socket.send(gui);

        byte[] buffer = new byte[2048];
        DatagramPacket nhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(nhan);

        String s = new String(nhan.getData(), 0,nhan.getLength()).trim();
        String[] parts = s.split(";");
        String part1 = parts[0];
        String part2 = parts[1];

        String[] words = part2.trim().split("\\s+");
        Arrays.sort(words, (w1, w2) -> w2.compareToIgnoreCase(w1));

        String res = part1 + ";" + String.join(",", words);

        DatagramPacket gui2 = new DatagramPacket(res.getBytes(), res.length(), add, port);
        socket.send(gui2);

        socket.close();

    }
}