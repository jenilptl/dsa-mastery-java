package Arraylist;

import java.util.ArrayList;
import java.util.List;

public class Practice {

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        System.out.println(list);
        System.out.println(list.get(1));
        list.set(1, 99);
        System.out.println(list);
        System.out.println(list.size());
    }
}