package org.example.string;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupAnagram {
    public static void main(String[] args) {
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        groupAnagrams(strs);
    }

    private static void groupAnagrams(String[] strs) {
        Map<String , List<String>> map = Arrays.stream(strs)
                .collect(Collectors.groupingBy(w -> {
                    char[] ch = w.toCharArray();
                    Arrays.sort(ch);
                    return new String(ch);
                }));

        System.out.println(map.values());
    }
}
