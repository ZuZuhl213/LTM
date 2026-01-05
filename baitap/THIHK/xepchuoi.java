package baitap.THIHK;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class xepchuoi {

    public static class item {
        String value;
        int index;

        public item(String value, int index) {
            this.value = value;
            this.index = index;
        }
    }
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();

        InetAddress add = InetAddress.getByName("203.162.10.109");
        int port = 2207;

        String msv = ";B22DCVT205;9LlR7Xwh";
        DatagramPacket gui = new DatagramPacket(msv.getBytes(), msv.length(), add, port);
        socket.send(gui);

        byte[] buffer = new byte[1024];
        DatagramPacket nhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(nhan);

        String s = new String(nhan.getData(), 0 , nhan.getLength()).trim();

        String[] parts = s.split(";");
        String id = parts[0];
        String a = parts[1];

        String[] arrs = a.split(",");
        List<item> list = new ArrayList<>();

        for(String arr : arrs) {
            String[] a1 = arr.split(":");
            String value = a1[0];
            int index = Integer.parseInt(a1[1]);
            list.add(new item(value, index));
        }

        Collections.sort(list, (b1, b2) -> Integer.compare(b1.index, b2.index));

        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < list.size(); i++) {
            sb.append(list.get(i).value);
            if( i  < list.size() - 1) sb .append(",");
        }

        String res = id + ";" + sb.toString();

        DatagramPacket gui2 = new DatagramPacket(res.getBytes(), res.length(), add, port);
        socket.send(gui2);

        socket.close();

        

        

        
    }
}
