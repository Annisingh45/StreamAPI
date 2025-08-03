package com.bridgelabz.stream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FilterEvenNumbers {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(12);
        list.add(3);
        list.add(45);
        list.add(18);
        list.add(10);

        System.out.println(list);
        System.out.println("After filtering the list..get the even value");

        Stream<Integer> stream = list.stream();
        List<Integer> evenNumberList = stream.filter(integer -> integer % 2 == 0).collect(Collectors.toList());

        System.out.println(evenNumberList);
    }
}
