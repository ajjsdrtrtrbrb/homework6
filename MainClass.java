package org.homework6;

import java.sql.SQLOutput;
import java.util.List;

public class MainClass {
    public static void main(String[] args) {
        WorkWithList workWithList = new WorkWithList();
        workWithList.max(List.of(5, 8, 5, 9, 2, 4, 69, 885));
        workWithList.reverse(List.of(1, 2, 3, 4, 5, 6, 7));
        System.out.println("-".repeat(5) + " work with String " + "-".repeat(5));
        String string = " Test_.  String, Test1 ,  Part2  ";
        workWithString(string);
    }

    public static void workWithString(String string) {
        //trim and length
        String s1 = string.trim();
        s1 = s1.replaceAll("[_,.]", "");
        System.out.println("length is " + s1.length());
        //substring uppercase
        String s2 = string.substring(9, 21).replace(",", ";").toUpperCase();
        System.out.println(s2);;
        //split check first symbol
        String[] mas = string.split(",");
        for (String s : mas) {
            String t = s.trim();
            if (t.isEmpty()) continue;
            char ch = t.charAt(0);
            if (ch == 't' || ch == 'T')
                System.out.println("Перший символ - " + ch + " у елементі " + t);
            else
                System.out.println("Перший не порожній символ " + ch);
        }
        //change s by y
        String trimmed = string.trim();
        int index = trimmed.indexOf('s');
        String replaced = trimmed;
        if (index != -1) {
            replaced = trimmed.substring(0, index) + "y" + trimmed.substring(index + 1);
        }
        System.out.println(replaced);
    }

}
