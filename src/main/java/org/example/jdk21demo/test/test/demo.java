package org.example.jdk21demo.test.test;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 文件描述
 *
 * @author Meng
 * @version 1.0
 * @date 2025-08-01 12:17:47
 */
public class demo {
    private static Map<Character,Integer> countCharacter(String s) {
        char[] charArray = s.toCharArray();
        Map<Character,Integer> map = new HashMap<>();
        for (char c : charArray) {
            map.merge(c,1,Integer::sum);
        }
        return map;
    }
    private static Map<Character, List<String>> groutString(String []s) {
        Map<Character,List<String>> map = new HashMap<>();
        for (String str : s) {
            char[] chars = str.toCharArray();
            char c = chars[0];
            map.computeIfAbsent(c,k-> new ArrayList<>()).add(str);
        }
        return map;
    }
    private static Map<String, Integer> addTen(Map<String, Integer> map) {
        for (Map.Entry<String, Integer> entry: map.entrySet()) {
            map.computeIfPresent(entry.getKey(), (k,v)-> v + 10);
        }
        return map;
    }
    private static Map<String,Integer> userScoreAdd(Map<String,Integer> po) {
        po.merge("u1",10,Integer::sum);
        po.merge("u2",5,Integer::sum);
        po.merge("u1",20,Integer::sum);
        po.merge("u3",7,Integer::sum);
        po.merge("u2",5,Integer::sum);
        return po;
    }
    private static Map<String,Integer> mergeMap(Map<String,Integer> po, Map<String,Integer> bo) {
        Map<String, Integer> finalMap = new HashMap<>();
        Stream.of(po,bo).
                flatMap(m -> m.entrySet().stream())
                .forEach(e -> finalMap.merge(e.getKey(),e.getValue(),Integer::sum
                ));

        for (Map.Entry<String, Integer> entry: po.entrySet()) {
            finalMap.merge(entry.getKey(), entry.getValue(), Integer::sum);
        }
        for (Map.Entry<String, Integer> entry: bo.entrySet()) {
            finalMap.merge(entry.getKey(), entry.getValue(), Integer::sum);
        }
        return finalMap;
    }

    private static Map<String,Integer> mergeList(List<String> po, List<String> bo) {
        po = List.of("a,b","c,d");
        System.out.println(po.stream().map(s -> s.split(",")).collect(Collectors.toSet()));
//        Stream.of(po,bo).
//                flatMap(o -> o.size()).collect(Collectors.toCollection())
//                ));


        return new HashMap<>();
    }

    public static void main(String[] args) {
        List<String> po;
        po = List.of("a,b","c,d");
        Set<String[]> collect = po.stream().map(s -> s.split(",")).collect(Collectors.toSet());
        Set<String> strings1 = po.stream().flatMap(s -> Arrays.stream(s.split(","))).collect(Collectors.toSet());
        collect.forEach(strings -> {
            System.out.println(strings);
        });


//        System.out.println(countCharacter("hello"));
//        String[] words = {"apple", "ant", "banana", "ball", "cat"};
//        System.out.println(groutString(words));
//        Map<String, Integer> scoreMap = new HashMap<>();
//        scoreMap.put("Tom", 60);
//        scoreMap.put("Jerry", 80);
//        System.out.println(addTen(scoreMap));
//        Map<String,Integer> integerMap = new HashMap<>();
//        System.out.println(userScoreAdd(integerMap));
        //        Map<Integer,String> map = new LinkedHashMap<Integer,String>();
//        Map<String,String> map1 = new HashMap<String,String>();
//        map.put(1,"<UNK>");
//        map.put(21,"<UNK>");
//        map.put(3,"<UNK>");
//        map.put(4,"<UNK>");
//        map.put(5,"<UNK>");
//        map.put(6,"<UNK>");
//        map.put(7,"<UNK>");
//        System.out.println(map.toString());
//        map.putIfAbsent(1,"6456");
//        map.putIfAbsent(8,"6456");
//        System.out.println(map.toString());
//        String s = map.computeIfPresent(1, (k,v) -> v.toLowerCase());
//        map1.putIfAbsent("6456",s);
//        System.out.println(s+map);
//        String s1 = map1.merge("6456", "s", (k, v) -> v + k);
//        System.out.println(map1);
//        System.out.println(s1);
    }
}
