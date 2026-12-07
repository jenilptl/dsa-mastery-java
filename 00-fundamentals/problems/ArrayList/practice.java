package arraylist;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Practice {

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        List<Integer> sized = new ArrayList<>(100);

        list.add(10);
        list.addAll(List.of(20, 30, 40, 50));
        System.out.println("after add and addAll: " + list);

        list.add(0, 60);
        System.out.println("after add(0, 60): " + list);

        System.out.println("get(2): " + list.get(2));

        list.set(2, 99);
        System.out.println("after set(2, 99): " + list);

        System.out.println("size: " + list.size());
        System.out.println("contains(99): " + list.contains(99));

        Collections.sort(list);
        System.out.println("after sort: " + list);

        System.out.println("indexOf(40): " + list.indexOf(40));

        list.remove(0);
        System.out.println("after remove(0): " + list);

        list.remove(Integer.valueOf(40));
        System.out.println("after remove(Integer.valueOf(40)): " + list);

        list.removeIf(x -> x > 90);
        System.out.println("after removeIf: " + list);

        List<Integer> copy = new ArrayList<>(list);
        System.out.println("copy: " + copy);

        int[] arr = list.stream().mapToInt(Integer::intValue).toArray();
        System.out.println("array: " + Arrays.toString(arr));

        list.clear();
        System.out.println("after clear: " + list);
        System.out.println("isEmpty: " + list.isEmpty());
        System.out.println("copy after clear: " + copy);
        System.out.println("sized list size: " + sized.size());
    }
}