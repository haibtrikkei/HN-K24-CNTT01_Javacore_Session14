package set_object;

import java.util.HashSet;
import java.util.Set;

public class DanhSach_Set {
    public static void main(String[] args) {
        Set<Student> set = new HashSet<Student>();

        set.add(new Student(1,"Tiến","tien@gmail.com"));
        set.add(new Student(1,"Tiến","tien@gmail.com"));
        set.add(new Student(2,"Tiến","tien@gmail.com"));
        set.add(new Student(1,"Bình","binh@gmail.com"));
        set.add(new Student(3,"Đông","dong@gmail.com"));

        System.out.println("Danh sách sinh viên: ");
        for(Student s: set){
            System.out.println(s);
        }
    }
}
