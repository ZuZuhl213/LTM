package RMI;

import java.rmi.*;
import java.rmi.registry.*;
import java.util.*;


public class IFoJ6JOs {
    public static void main(String[] args) throws Exception {
        Registry rg = LocateRegistry.getRegistry("203.162.10.109", 1099);
        CharacterService sv = (CharacterService) rg.lookup("RMICharacterService");

        String msv = "B22DCVT205";
        String qcode = "IFoJ6JOs";

        String s = sv.requestCharacter(msv, qcode);

        Map<Character, Integer> freq = new LinkedHashMap<>();
        for(char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        StringBuilder sb = new StringBuilder("{");
        for(Map.Entry<Character, Integer> entry : freq.entrySet()) {
            sb.append("\"").append(entry.getKey()).append("\"").append(": ").append(entry.getValue()).append(", ");
        }

        sb.setLength(sb.length() - 2);
        sb.append("}");

        String res = sb.toString();
        System.out.println("Result: " + res);

        sv.submitCharacter(msv, qcode, res);
    }
}
