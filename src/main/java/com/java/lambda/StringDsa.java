package com.java.lambda;

class StringDsa {
    public static void main(String[] args) {
        StringDsa str = new StringDsa();
        System.out.println(str.reverseWords("saichand    hi  jmdksd kjj"));
    }

    public boolean isSubsequence(String s, String t) {
        if (s.length() == 0 || t.length() != 0)
            return true;
        if (t.length() == 0)
            return true;
        int left_s = 0;
        int left_lenght = s.length();
        for (int i = 0; i < t.length(); i++) {
            if (t.charAt(i) == s.charAt(left_s)) {
                left_s++;
            }
        }
        return left_s == left_lenght ? true : false;
    }

    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        s = s.toLowerCase();
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }
            if (Character.isLetterOrDigit(s.charAt(left)) != Character.isLetterOrDigit(s.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public String convert(String s, int numRows) {
        String[] str = new String[numRows];
        for (int i = 0; i < numRows; i++) {
            str[i] = "";
        }
        int i = 0;
        while (i < s.length()) {
            for (int index = 0; index < numRows && i < s.length(); index++) {
                str[index] += s.charAt(i++);
            }
            for (int index = numRows - 2; index > 0; index--) {
                str[index] += s.charAt(i++);
            }
        }
        String result = "";
        for (String srow : str) {
            result += srow;
        }
        return result;
    }

    public String reverseWords(String s) {
        s = s.trim();
        String[] string_array = s.split(" ");
        String new_string = "";
        for(int i=string_array.length -1; i>=0; i--){
            if(string_array[i] == "") continue;
            new_string += " "+ string_array[i];
        }
        return new_string.trim();
    }
}