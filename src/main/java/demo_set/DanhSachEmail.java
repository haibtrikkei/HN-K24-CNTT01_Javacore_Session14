package demo_set;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class DanhSachEmail {
    public static void main(String[] args) {
        Set<String> emails = new HashSet<String>();

        emails.add("binh@gmail.com");
        emails.add("binh@gmail.com");
        emails.add("binh@gmail.com");
        emails.add("binh@gmail.com");
        emails.add("cuong@hotmail.com");
        emails.add("lan@gmail.com");
        emails.add("lan@gmail.com");
        emails.add("lan@gmail.com");
        emails.add("tien@gmail.com");
        emails.add("tien@gmail.com");

        System.out.println("Danh sách email: ");
        System.out.println("\nCach 1 - Sử dụng for-each: ");
        for (String email : emails) {
            System.out.println(email);
        }

        System.out.println("\nCach 2 - Duyệt bằng iterator: ");
        Iterator<String> it = emails.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
