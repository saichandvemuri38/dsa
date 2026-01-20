package com.java.lambda;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class HashMapDsa {
    public static void main(String[] args) {
        containsNearbyDuplicate(new int[]{1,2,3,1}, 3);
    }

    public static int maxNumberOfBalloons(String text) {
        ConcurrentHashMap<Character, Integer> map = new ConcurrentHashMap<>();
        for (int i = 0; i < text.length(); i++) {
            map.put(text.charAt(i), map.getOrDefault(text.charAt(i), 0) + 1);
        }
        int min = map.getOrDefault('b', 0);
        min = Math.min(map.getOrDefault('b', 0), min);
        min = Math.min(map.getOrDefault('a', 0), min);
        min = Math.min(map.getOrDefault('l', 0) / 2, min);
        min = Math.min(map.getOrDefault('o', 0) / 2, min);
        min = Math.min(map.getOrDefault('n', 0), min);
        return min;

    }

    public int numIdenticalPairs(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        int count = 0;
        for (Integer i:map.values()) {
            count+= (i*(i-1))/2;
        }
        return count;
    }
    public boolean isIsomorphic(String s, String t) {
        HashMap<Character, Character> map = new HashMap<>();
        for(int i=0; i<s.length();i++){
            if(map.containsKey(s.charAt(i))){
                if(map.get(s.charAt(i)) != t.charAt(i)){
                    return false;
                }
            }else{
                if(map.containsValue(t.charAt(i))){
                    return false;
                }
                map.put(s.charAt(i), t.charAt(i));
            }
        }
        return true;
    }
    public static boolean canConstruct(String ransomNote, String magazine) {
        int ransomInt = 0;
        String[] r = ransomNote.split("");
        String[] m = magazine.split("");
        Arrays.sort(r);
        Arrays.sort(m);
        
        for(int i=0; i<m.length && ransomInt < ransomNote.length();i++){
            if(r[ransomInt].equals(m[i])){
                ransomInt++;
            }
        }
        return ransomNote.length() == ransomInt;
    }

    public static boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer, List<Integer>> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){ 
            map.computeIfAbsent(nums[i], key -> new ArrayList<>()).add(i);
        }
        for(List<Integer> m: map.values()){
            PriorityQueue<Integer> priorityQueue = new PriorityQueue<>(Comparator.reverseOrder());
            for(Integer n: m){
                if(priorityQueue.peek() <= Math.abs(k-n)){
                    return true;
                }
                priorityQueue.add(n);
            }
        }
        return false;
    }
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();
        HashMap<String, List<String>> map = new HashMap<>();
        for(String s: strs){
          String[] char_array =  s.split("");
          Arrays.sort(char_array);
          String sorted = String.join("", char_array);
          map.computeIfAbsent(sorted, key -> new ArrayList()).add(s);
        }
        for(List<String> l: map.values()){
            res.add(l);
        }
        return res;
    }
}
