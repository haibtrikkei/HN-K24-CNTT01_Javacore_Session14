package demo_map;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class TaoDanhSach {
    public static void main(String[] args) {
        Map<Integer, String> list = new HashMap<>();

        list.put(1, "Cường");
        list.put(1, "Cường");
        list.put(1, "Cường");
        list.put(2, "Đức");
        list.put(1, "Nam");

        System.out.println("Duyệt bằng iterator theo key set: ");
        Set<Integer> listKeys = list.keySet();
        for (Integer key : listKeys) {
            System.out.println(key + ": " + list.get(key));
        }

        System.out.println("Duyệt bằng for-entry: ");
        for (Map.Entry<Integer, String> obj : list.entrySet()) {
            System.out.println(obj.getKey() + ": " + obj.getValue());
        }
    }
}
