package baitap.UDP;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;

public class RbY5k3Go {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress add = InetAddress.getByName("203.162.10.109");
        int port = 2207;

        String msv = ";B22DCVT205;RbY5k3Go";

        DatagramPacket gui = new DatagramPacket(msv.getBytes(), msv.length(), add, port);
        socket.send(gui);

        byte[] buffer = new byte[2048];
        DatagramPacket nhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(nhan);

        String s = new String(nhan.getData(), 0, nhan.getLength()).trim();
        
        String[] parts = s.trim().split(";");
        String part0 = parts[0];
        int n = Integer.parseInt(parts[1]);
        int k = Integer.parseInt(parts[2]);
        String part1 = parts[3];

        String[] nums = part1.split(",");

        int[] arr = new int[n];

        for(int i = 0; i < n; i++){
            arr[i] = Integer.parseInt(nums[i]);
        }

        List<Integer> list = new ArrayList<>();
        for(int i = 0; i <= n - k; i++) {
            int max = arr[i];
            for(int j = i; j < i + k; j++) {
                if(max < arr[j])
                    max = arr[j];
            }
            list.add(max);
        }

        StringBuilder res = new StringBuilder();
        for(int i = 0; i < list.size(); i++) {
            res.append(list.get(i));
            if(i < list.size() - 1)
                res.append(",");
        }

        String result = part0 + ";" + res.toString();

        DatagramPacket gui2 = new DatagramPacket(result.getBytes(), result.length(), add, port);
        socket.send(gui2);

        socket.close();


    }
}
