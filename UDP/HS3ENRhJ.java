package UDP;
import java.io.*;
import java.net.*;
import java.util.*;
public class HS3ENRhJ {

    public static String CHtitile(String s) {
        s = s.toLowerCase();
        String[] words = s.split("\\s+");
        for(int i = 0; i < words.length; i++) {
            words[i] = Character.toUpperCase(words[i].charAt(0)) + words[i].substring(1);
        }
        return String.join(" ", words);

    }

    public static String CHauthor(String s) {
        s = s.toLowerCase();
        String[] words = s.split("\\s+");
        String ho = words[0].toUpperCase();
        StringBuilder ten = new StringBuilder();
        for(int i = 1; i < words.length; i++) {
            ten.append(Character.toUpperCase(words[i].charAt(0)))
                .append(words[i].substring(1))
                .append(" ");
        }
        return ho + ", " + ten.toString().trim();

    }

    public static String CHcode(String s) {
        return s.substring(0,3) + "-" + s.substring(3, 4) + "-" + s.substring(4, 6) + "-" + s.substring(6, 12) + "-" + s.substring(12);
    }

    public static String CHdate(String s ) {
        String[] nums = s.split("-");
        if (nums[1].length() < 2)
            nums[1] = "0" + nums[1];
        return nums[1] + "/" + nums[0];  
    }
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        InetAddress add = InetAddress.getByName("203.162.10.109");
        int port = 2209;

        String msv = ";B22DCVT205;HS3ENRhJ";

        DatagramPacket gui = new DatagramPacket(msv.getBytes(), msv.length(), add, port);
        socket.send(gui);

        byte[] buffer = new byte[2048];
        DatagramPacket nhan = new DatagramPacket(buffer, buffer.length);
        socket.receive(nhan);

        String id = new String(nhan.getData(),0 , 8);
        
        ByteArrayInputStream bis = new ByteArrayInputStream(nhan.getData(), 8, nhan.getLength() - 8);
        ObjectInputStream ois = new ObjectInputStream(bis);

        Book book = (Book) ois.readObject();

        System.out.println("📚 Nhận Book: " + book);

        book.setTitle(CHtitile(book.getTitle()));
        book.setAuthor(CHauthor(book.getAuthor()));
        book.setIsbn(CHcode(book.getIsbn()));
        book.setPublishDate(CHdate(book.getPublishDate()));

        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(bos);
        oos.writeObject(book);
        oos.flush();

        byte[] gui2 = new byte[8 + bos.size()];
        System.arraycopy(id.getBytes(), 0, gui2, 0, 8);
        System.arraycopy(bos.toByteArray(), 0, gui2, 8, bos.size());

        DatagramPacket gui3 = new  DatagramPacket(gui2, gui2.length, add, port);
        socket.send(gui3);

        socket.close();

    }
}
