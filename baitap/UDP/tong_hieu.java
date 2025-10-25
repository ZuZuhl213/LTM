package baitap.UDP;
import java.net.*;
import java.io.*;
import java.math.BigInteger;

public class tong_hieu {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress add = InetAddress.getByName("203.162.10.109");
        int port = 2207;

        String msv = ";B22DCVT205;5cBU4O5M";
        DatagramPacket gui = new DatagramPacket(msv.getBytes(), msv.length(), add, port);
        socket.send(gui);

        byte[] buffer = new byte[2048];
        DatagramPacket nhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(nhan);

        String s = new String(nhan.getData(), 0, nhan.getLength()).trim();
        String[] parts = s.split(";");
        String part1 = parts[0];
        String part2 = parts[1];
        String part3 = parts[2];

        BigInteger a = new BigInteger(part2);
        BigInteger b = new BigInteger(part3);

        BigInteger sum = a.add(b);
        BigInteger dif = a.subtract(b);


        String res = part1 + ";" + sum + "," + dif;
        DatagramPacket gui2 = new DatagramPacket(res.getBytes(), res.length(), add, port);
        socket.send(gui2);

        socket.close();


    }    
}
