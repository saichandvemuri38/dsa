package com.java.lambda;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ArraysDSA {
    private static final Object lock = new Object(); // Object used as a monitor for synchronization
    private static boolean condition = false; // Shared condition variable

    public static void main(String[] args) {
//        // Consumer thread
//        Thread consumerThread = new Thread(() -> {
//            synchronized (lock) {
//                while (!condition) { // Wait until condition is true
//                    try {
//                        lock.wait(); // Wait for notification
//                    } catch (InterruptedException e) {
//                        e.printStackTrace();
//                    }
//                }
//                // Condition is true, consume the resource
//                System.out.println("Consumer: Resource consumed");
//            }
//        });
//
//        // Producer thread
//        Thread producerThread = new Thread(() -> {
//            // Produce the resource
//            System.out.println("Producer: Resource produced");
//            synchronized (lock) {
//                condition = true; // Set condition to true
//                lock.notify(); // Notify waiting threads
//            }
//        });
//
//        // Start consumer and producer threads
//        consumerThread.start();
//        producerThread.start();
        ArraysDSA arraysDSA = new ArraysDSA();
        arraysDSA.subarraysDivByK(new int[]{-1,2,9}, 2);
    }

    public int[] getConcatenation(int[] nums) {
        int[] res = new int[nums.length * 2];
        int count = 0;
        int j = 0;
        while (count < 2) {
            for (int i = 0; i < nums.length; i++) {
                res[j++] = nums[i];
            }
            count++;
        }
        return res;
    }

    public void test() {
        StringBuffer b = new StringBuffer();
        Thread t = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                b.append("a");
            }
        });
        t.start();
//        try{
////            t.join();
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
        System.out.println(b.toString());
    }

    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int left = 0;
        int maxCount = 0;
        int maxLen = 0;
        for (int right = 0; right < s.length(); right++) {
            freq[s.charAt(right) - 'A']++;
            maxCount = Math.max(maxCount, freq[s.charAt(right) - 'A']);
            // If replacements needed > k, shrink from left
            while ((right - left + 1) - maxCount > k) {
                freq[s.charAt(left) - 'A']--;
                left++;
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
    public void moveZeroes(int[] nums) {
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] != 0) {
                nums[left++] = nums[right];
            }
        }
        while (left < nums.length) {
            nums[left++] = 0;
        }
    }
    public int removeDuplicates(int[] nums) {
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] != nums[left]) {
                left++;
                nums[left] = nums[right];
            }
        }
        return left;

    }
    public int[] sortedSquares(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        int[] res = new int[nums.length];
        int index = nums.length - 1;
        while (left < right) {
            int leftSquare = nums[left] * nums[left];
            int rightSquare = nums[right] * nums[right];
            if (leftSquare < rightSquare) {
                res[index--] = rightSquare;
                right--;
            }else{
                res[index--] = leftSquare;
                left++;
            }
        }
        return res;
    }
    public String reverseVowels(String s) {
        int left = 0;
        int right = s.length() - 1;
        char[] chars = s.toCharArray();
        Set<Character> set = new HashSet();
        set.add('a');
        set.add('e');
        set.add('i');
        set.add('o');
        set.add('u');
        while (left < right) {
            while(left < right && !set.contains(Character.toLowerCase(chars[left]))) {
                left++;
            }
            while(right > left && !set.contains(Character.toLowerCase(chars[right]))) {
                right--;
            }
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
        }
        return new String(chars);
    }
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int count = 0;
        int[] prefixSum = new int[nums.length];
        prefixSum[0] = nums[0];

        for (int i = 1; i < nums.length; i++) {
            prefixSum[i] = prefixSum[i - 1] + nums[i];
        }
        for (int i = 0; i < prefixSum.length; i++) {
            if(prefixSum[i] == k) {
                count++;
            }
            int diff = prefixSum[i] - k;
            if(map.containsKey(diff)) {
                count += map.get(diff);
            }
            map.put(prefixSum[i], map.getOrDefault(prefixSum[i], 0) + 1);
        }
        return count;
    }
    public int subarraysDivByK(int[] nums, int k) {
        int n = nums.length;
        int preSum = 0;
        int ans = 0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        for (int i = 0; i < n; i++) {
            preSum = (preSum + nums[i]%k+k) % k;
            ans += map.getOrDefault(preSum, 0);
            map.put(preSum, map.getOrDefault(preSum, 0) + 1);
        }
        return ans;

    }
}
