package com.java.lambda.meta;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Day1 {
    public static void main(String[] args) {
        validPalindrome("abbda");
        customSortString("abc", "dfgeeabcd");
        checkItTravels(new int[]{2, 3, 1, 1, 0, 4});
        minRemoveToMakeValid("(a(b(c)d)");
    }

    public static boolean validPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {

            if (s.charAt(left) != s.charAt(right)) {
                String leftStr = s.substring(0, left) + s.substring(left + 1);
                String rightStr = s.substring(0, right) + s.substring(right + 1);
                return isPalindrome(leftStr) || isPalindrome(rightStr);
            }
            if (s.charAt(left) == s.charAt(right)) {
                left++;
                right--;
            }
        }
        return true;
    }

    public static boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static String addStrings(String num1, String num2) {
        int num1Length = num1.length() - 1;
        int num2Length = num2.length() - 1;
        int max = Math.max(num1Length, num2Length);
        int carry = 0;
        int min = Math.min(num1Length, num2Length);
        if (num1Length > num2Length) {
            String temp = num1;
            num1 = num2;
            num2 = temp;
        }
        StringBuilder result = new StringBuilder();
        while (min <= max && min >= 0) {
            int digit = num1.charAt(min--) - '0';
            int digit2 = num2.charAt(max--) - '0';
            int sum = digit + digit2 + carry;
            carry = sum / 10;
            result.append(sum % 10);
        }
        while (max >= 0) {
            int digit = num2.charAt(max--) - '0';
            int sum = digit + carry;
            carry = sum / 10;
            result.append(sum % 10);
        }
        if (carry > 0) {
            result.append(carry);
        }
        return result.reverse().toString();
    }

    public static String mergeAlternately(String word1, String word2) {
        int start = 0;
        int i = 0;
        int k = word1.length();
        int j = 0;
        int l = word2.length();
        StringBuilder result = new StringBuilder();
        while (i < k && j < l) {
            result.append(word1.charAt(i++));
            result.append(word2.charAt(j++));
        }
        while (i < k) {
            result.append(word1.charAt(i++));
        }
        while (j < l) {
            result.append(word2.charAt(j++));
        }
        return result.toString();
    }

    public static String toGoatLatin(String sentence) {
        String[] chars = sentence.split(" ");
        StringBuilder result = new StringBuilder();
        String vowels = "aeiouAEIOU";
        String a = "a";
        for (String c : chars) {
            String ref = "a";
            boolean vowel = false;
            String v = c.substring(0, 1);
            if (vowels.contains(v)) {
                vowel = true;
            }
            if (vowel) {
                String word = c + "ma" + a;
                result.append(word);
            } else {
                String intialWord = String.valueOf(c.charAt(0));
                String word = c.substring(1) + intialWord + "ma" + a;
                result.append(word);
            }
            a += ref;
            result.append(" ");
        }
        System.out.println(result);
        return result.toString().trim();
    }

    public static HashMap<Character, Integer> map = new HashMap<>();

    public static String customSortString(String order, String s) {
        for (int i = 0; i < order.length(); i++) {
            map.put(order.charAt(i), i);
        }
        char[] str = sortArray(s.toCharArray());
        return String.valueOf(str);

    }

    public static char[] sortArray(char[] arr) {
        if (arr == null || arr.length <= 1) {
            return arr;
        }
        int mid = arr.length / 2;
        char[] left = sortArray(Arrays.copyOfRange(arr, 0, mid));
        char[] right = sortArray(Arrays.copyOfRange(arr, mid, arr.length));
        return mergeSort(left, right);
    }

    public static char[] mergeSort(char[] left, char[] right) {
        char[] result = new char[left.length + right.length];
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            int leftValue = map.getOrDefault(left[i], Integer.MAX_VALUE);
            int rightValue = map.getOrDefault(right[j], Integer.MAX_VALUE);
            if (leftValue == rightValue) {
                result[k++] = left[i++];
                result[k++] = right[j++];
            } else if (leftValue < rightValue) {
                result[k++] = left[i++];
            } else {
                result[k++] = right[j++];
            }
        }
        while (i < left.length) {
            result[k++] = left[i++];
        }
        while (j < right.length) {
            result[k++] = right[j++];
        }
        return result;
    }

    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        if (n == 0) {
            return true;
        }
        for (int i = 0; i < flowerbed.length && n > 0; i++) {
            if (flowerbed[i] == 0) {
                if ((i == 0 || flowerbed[i - 1] == 0) && (i == flowerbed.length - 1 || flowerbed[i + 1] == 0)) {
                    flowerbed[i] = 1;
                    n--;
                    if (n == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean checkItTravels(int[] arr) {
        int farthestReach = 0;
        for (int i = 0; i < arr.length; i++) {
            if (i > farthestReach) {
                return false; // cannot reach this index
            }
            farthestReach = Math.max(farthestReach, i + arr[i]);
            if (farthestReach >= arr.length - 1) {
                return true; // reached the end
            }
        }
        return false;
    }

    public static String minRemoveToMakeValid(String s) {
        int open = 0;
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                open++;
                result.append(c);
            } else if (open > 0 && c == ')') {
                open--;
                result.append(c);
            } else if (c != ')') {
                result.append(c);
            }
        }
//        System.out.println(result.reverse().toString());
        int close = 0;
        for(int i = result.length() - 1; i >= 0; i--) {
            char c = result.charAt(i);
            if (c == ')') {
                close++;
            } else if (close == 0 && c == '(') {
                result.deleteCharAt(i);
            }else if(close > 0 && c == '('){
                close--;
            }
        }
        return result.toString();
    }
}
