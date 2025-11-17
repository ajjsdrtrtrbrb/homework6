package org.homework6;

import java.util.ArrayList;
import java.util.List;

public class WorkWithList {
    public Integer max(List<Integer> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("list is empty");
        }
        int max = list.get(0);
        for (Integer s : list) {
            if (s > max)
                max = s;
        }
        System.out.println("max " + max);
        return max;
    }

    public List<Integer> reverse(List<Integer> list) {
        List<Integer> result = new ArrayList<>();
        for (int i = list.size() - 1; i >= 0; i--) {
            result.add(list.get(i));
        }
        for (Integer s : result) {
            System.out.print(s + " ");
        }
        System.out.println();
        return result;
    }
}
