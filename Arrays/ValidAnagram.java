package Arrays;
/*
Given two strings s and t, return true if the two strings are anagrams of each other,
otherwise return false.

An anagram is a string that contains the exact same characters as another string,
but the order of the characters can be different.

Practice_Java_Topics.Example 1:

Input: s = "racecar", t = "carrace"

Output: true
 */

import java.util.*;
public class ValidAnagram {
    public boolean isAnagram(String s, String t) {

        int sLen=s.length();
        int tLen=t.length();
        if(sLen!=tLen)
            return false;
        int[] freq=new int[26];
        for(int i=0;i<sLen;i++)
        {
            freq[s.charAt(i)-'a']++;
            freq[t.charAt(i)-'a']--;
        }
        for(int i=0;i<26;i++)
        {
            if(freq[i]!=0)
                return false;
        }
        return true;
    }
}

