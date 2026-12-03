package Arrays;
/*
Given a string s, find the first non-repeating character in it and return its index.
If it does not exist, return -1.

Practice_Java_Topics.Example 1:
Input: s = "leetcode"
Output: 0
Explanation:
The character 'l' at index 0 is the first character that does not occur at any other index.

Practice_Java_Topics.Example 2:
Input: s = "loveleetcode"
Output: 2

Practice_Java_Topics.Example 3:
Input: s = "aabb"
Output: -1
 */
public class FirstUniqueCharacterInStr {
    public int firstUniqChar(String s) {

        // int[] freq=new int[26];
        // for(int i=0;i<s.length();i++)
        // {
        //     int in=s.charAt(i)-'a';
        //     if(freq[in]>0)
        //         continue;
        //     int index = s.lastIndexOf(in+'a');
        //     if(i==index)
        //         return i;
        //     freq[in]++;
        // }
        // return -1;
        int ans = Integer.MAX_VALUE;
        for(int i='a';i<='z';i++){
            int index = s.indexOf(i);
            if(index != -1 && index == s.lastIndexOf(i))
                ans = Math.min(ans,index);
        }
        if(ans == Integer.MAX_VALUE)
            return -1;
        return ans;
    }
}
