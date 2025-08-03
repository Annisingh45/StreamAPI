package com.bridgelabz.stream;

import java.util.List;

public class StreamOperationsMain {
    public static void main(String[] args) {
        List<Integer> list=List.of(12,9,4,7,2,10,45);
        List<Integer> list1= StreamOperations.getOdd(list);
        List<Integer> list2= StreamOperations.getSquare(list);

        System.out.println(list);
        System.out.println(list1);
        System.out.println(list2);

        List<String> list3=List.of("Anni","Khushi","Nitish","Lisa","Rama","Sita");
        List<String> list4=StreamOperations.getNameGreatherThan8(list3);
        System.out.println(list4);

        List<String> list5=StreamOperations.getNameINUpperCase(list3);
        System.out.println(list5);

        List<String> list6=StreamOperations.getNameListInSortedOrder(list3);
        System.out.println(list6);

    }
}
