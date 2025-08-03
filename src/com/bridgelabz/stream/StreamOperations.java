package com.bridgelabz.stream;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamOperations {
    public static List<Integer> getOdd(List<Integer> list)
    {
        Stream<Integer> stream=list.stream();
         List<Integer> evenNumber=stream.filter(integer -> integer%2!=0).collect(Collectors.toList());
        return evenNumber;
    }

    public  static List<Integer> getSquare(List<Integer> list)
    {
        Stream<Integer> stream=list.stream();
        List<Integer> squareOfNumber=stream.map(integer -> integer*integer).collect(Collectors.toList());
        return squareOfNumber;

    }

    public static List<String> getNameGreatherThan8(List<String> names)
    {
        Stream<String> nameList=names.stream();
       List<String> updatedList =nameList.filter(name->name.length()>5).collect(Collectors.toList());
       return updatedList;
    }

    public static List<String> getNameINUpperCase(List<String> name)
    {
        Stream<String> nameList=name.stream();
        List<String> updatedList =nameList.map(string -> string.toUpperCase()).collect(Collectors.toList());
        return updatedList;
    }

    public static List<String> getNameListInSortedOrder(List<String> name)
    {
        Stream<String> stream=name.stream();
        List<String> sortedNames=stream.sorted().collect(Collectors.toList());
        return  sortedNames;
    }


}
