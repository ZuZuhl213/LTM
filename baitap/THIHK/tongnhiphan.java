package baitap.THIHK;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.Socket;

public class tongnhiphan {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();

        InetAddress add = InetAddress.getByName("203.162.10.109");
        int port = 2208;

        String msv = ";B22DCVT205;U68usssC";
        DatagramPacket gui = new DatagramPacket(msv.getBytes(), msv.length(), add, port);
        socket.send(gui);

        byte[] buffer = new byte[1024];
        DatagramPacket nhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(nhan);

        String s = new String(nhan.getData(), 0, nhan.getLength()).trim();

    
        String[] parts = s.split(";");
        String part1 = parts[0];
        String part2 = parts[1];

        String[] binarys = part2.split(",");
        String b1 = binarys[0];
        String b2 = binarys[1];

        int num1 = Integer.parseInt(b1, 2);
        int num2 = Integer.parseInt(b2, 2);
        int sum = num1 + num2;

        String res = part1 + ";" + sum;

        DatagramPacket gui2 = new DatagramPacket(res.getBytes(), res.length(), add, port);
        socket.send(gui2);

        socket.close();
    }
}
