package UDP;

import UDP.Student;
import java.io.*;
import java.net.*;

public class chuanhoa {
    public static String chuanhoaten(String s) {
        s = s.toLowerCase().trim();
        String[] words = s.split("\\s+");
        for(int i = 0; i < words.length; i++) {
            words[i] = Character.toUpperCase(words[i].charAt(0)) + words[i].substring(1);
        }
        return String.join(" ", words);
    }
    public static String email(String s) {
        s = s.toLowerCase().trim();
        String[] words = s.split("\\s+");
        StringBuilder email = new StringBuilder();
        email.append(words[words.length - 1]);
        for(int i = 0; i < words.length - 1; i++) {
            email.append(words[i].charAt(0));
        }
        email.append("@ptit.edu.vn");
        return email.toString();
    }
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress add = InetAddress.getByName("203.162.10.109");
        int port = 2209;

        String msv = ";B22DCVT205;CS8nFmqT";
        DatagramPacket gui = new DatagramPacket(msv.getBytes(), msv.length(),add, port);
        socket.send(gui);

        byte[] buffer = new byte[2048];
        DatagramPacket nhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(nhan);

        String rq = new String(nhan.getData(),0,8);
        ByteArrayInputStream input = new ByteArrayInputStream(nhan.getData(), 8,nhan.getLength() - 8);
        ObjectInputStream in = new ObjectInputStream(input);
        Student student = (Student)in.readObject();

        student.setName(chuanhoaten(student.getName()));
        student.setEmail(email(student.getName()));

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        ObjectOutputStream out = new ObjectOutputStream(output);
        
        out.writeObject(student);
        out.flush();

        byte[] gui2 = new byte[8 + output.size()];
        System.arraycopy(rq.getBytes(), 0, gui2, 0 , 8);
        System.arraycopy(output.toByteArray(), 0, gui2, 8, output.size());

        DatagramPacket gui3 = new DatagramPacket(gui2, gui2.length, add, port);
        socket.send(gui3);

        socket.close();
    }
        
}


