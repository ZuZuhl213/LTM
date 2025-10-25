package baitap.UDP;
  
import java.io.*;
import java.net.*;
import java.util.*;

public class secondmax_min {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress add = InetAddress.getByName("203.162.10.109");
        int port = 2207;

        String msv = ";B22DCVT205;GokBL53e";

        DatagramPacket gui = new DatagramPacket(msv.getBytes(), msv.length(), add, port);
        socket.send(gui);

        byte[] buffer = new byte[2048];
        DatagramPacket nhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(nhan);

        String s = new String(nhan.getData(), 0, nhan.getLength()).trim();
        String[] parts = s.split(";");
        String part1 = parts[0];
        String part2 = parts[1];
        String[] nums = part2.split(",");
        int[] a = new int[nums.length];
        for(int i = 0; i < nums.length; i++){
            a[i] = Integer.parseInt(nums[i]);
        }
        int min1 = Integer.MAX_VALUE, min2 = Integer.MAX_VALUE;
        int max1 = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE;

        for(int x : a) {
            if(x < min1){
                min2 = min1;
                min1 = x;
            }
            else if(x > min1 && x < min2)
                min2 = x;

            if(x > max1){
                max2 = max1;
                max1 = x;
            }
            else if ( x < max1 && x > max2)
                max2 = x;
        }

        String res = part1 + ";" + max2 + "," + min2;

        DatagramPacket gui2 = new DatagramPacket(res.getBytes(), res.length(), add, port);
        socket.send(gui2);

        socket.close();

    }
}
