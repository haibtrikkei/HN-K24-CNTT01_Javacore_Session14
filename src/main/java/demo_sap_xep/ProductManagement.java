package demo_sap_xep;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class ProductManagement {
    public static void main(String[] args) throws ParseException {
        List<Product> list = new ArrayList<>();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        list.add(new Product(4,"Máy tính",sdf.parse("12/05/2024"),12000000));
        list.add(new Product(3,"Điện thoại",sdf.parse("28/10/2025"),5000000));
        list.add(new Product(2,"Tivi",sdf.parse("31/11/2025"),8000000));
        list.add(new Product(1,"Bánh kẹo",sdf.parse("10/10/2026"),200000));

        System.out.println("Danh sách ban đầu: ");
        for (Product p : list) {
            System.out.println(p);
        }

        System.out.println("\n Sắp xếp danh sách tăng dần theo id: ");
        Collections.sort(list);
        for (Product p : list) {
            System.out.println(p);
        }

        System.out.println("\n Sắp xếp danh sách giảm dần theo giá: ");
        Comparator<Product> comparator = new Comparator<Product>() {
            @Override
            public int compare(Product o1, Product o2) {
                return Double.compare(o2.getPrice(), o1.getPrice());
            }
        };
        list.sort(comparator);
        for (Product p : list) {
            System.out.println(p);
        }

        System.out.println("\n Sắp xếp ngày hết hạn tăng dần: ");
        Comparator<Product> compareExpire = new  Comparator<Product>() {

            @Override
            public int compare(Product o1, Product o2) {
                return o1.getExpireDate().compareTo(o2.getExpireDate());
            }
        };
        list.sort(compareExpire);
        for (Product p : list) {
            System.out.println(p);
        }
    }
}
