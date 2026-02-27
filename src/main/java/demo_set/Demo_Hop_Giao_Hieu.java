package demo_set;

import java.util.HashSet;
import java.util.Set;

public class Demo_Hop_Giao_Hieu {
    public static void main(String[] args) {
        Set<Integer> set1 = new HashSet<Integer>();
        Set<Integer> set2 = new HashSet<>();

        set1.add(1);
        set1.add(2);
        set1.add(5);
        set1.add(6);

        set2.add(1);
        set2.add(2);
        set2.add(3);
        set2.add(4);

        System.out.println("Tập hợp thứ nhất: ");
        for(Integer i:set1){
            System.out.print(i+" ");
        }

        System.out.println("\nTập hợp thứ hai: ");
        for(Integer i:set2){
            System.out.print(i+" ");
        }

        Set<Integer> hop = new  HashSet<>();
        hop.addAll(set1);
        hop.addAll(set2);
        System.out.println("\n\nHợp của 2 tập hợp là: ");
        for(Integer i:hop){
            System.out.print(i+" ");
        }

        Set<Integer> giao = new   HashSet<>();
        giao.addAll(set1);
        giao.retainAll(set2);
        System.out.println("\nGiao của 2 tập hợp là: ");
        for(Integer i:giao){
            System.out.print(i+" ");
        }

        Set<Integer> hieu = new HashSet<>();
        hieu.addAll(set1);
        hieu.removeAll(set2);
        System.out.println("\nHiệu của 2 tập hợp là: ");
        for(Integer i:hieu){
            System.out.print(i+" ");
        }
    }
}
