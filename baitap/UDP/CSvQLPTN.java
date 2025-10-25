package baitap.UDP;
import java.io.*;
import java.util.*;
import java.net.*;


public class CSvQLPTN {
    public static String remove(String s1, String s2){
        StringBuilder sb = new StringBuilder();
        for(int  i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);
            if(!s2.contains(String.valueOf(c))) {
                sb.append(c);
            }
        }
        return sb.toString();
    }
    public static void main(String[] args) throws Exception{
        DatagramSocket socket = new DatagramSocket();
        InetAddress add = InetAddress.getByName("203.162.10.109");
        int port = 2208;

        String msv = ";B22DCVT205;CSvQLPTN";
        DatagramPacket gui  = new DatagramPacket(msv.getBytes(), msv.length(), add, port);
        socket.send(gui);

        byte[] buffer = new byte[2048];
        DatagramPacket nhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(nhan);

        String s = new String(nhan.getData(), 0, nhan.getLength()).trim();
        String[] words = s.split(";");
        String part1 = words[0];
        String str1 = words[1];
        String str2 = words[2];

        String res = part1 + ";" + remove(str1, str2);

        DatagramPacket gui2 = new DatagramPacket(res.getBytes(), res.length(), add, port);
        socket.send(gui2);

        socket.close();
        
    }    
}
