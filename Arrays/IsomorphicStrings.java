package Arrays;
/*
Given two strings s and t, determine if they are isomorphic.

Two strings s and t are isomorphic if the characters in s can be replaced to get t.

All occurrences of a character must be replaced with another character while preserving
the order of characters. No two characters may map to the same character,
but a character may map to itself.



Practice_Java_Topics.Example 1:

Input: s = "egg", t = "add"

Output: true

Explanation:

The strings s and t can be made identical by:

Mapping 'e' to 'a'.
Mapping 'g' to 'd'.
Practice_Java_Topics.Example 2:

Input: s = "f11", t = "b23"

Output: false

Explanation:

The strings s and t can not be made identical as '1' needs to be mapped to both '2' and '3'.

Practice_Java_Topics.Example 3:

Input: s = "paper", t = "title"

Output: true



Constraints:

1 <= s.length <= 5 * 104
t.length == s.length
s and t consist of any valid ascii character.
 */
public class IsomorphicStrings {
    public boolean isIsomorphic(String s, String t) {
        int n=s.length();
        if(n!=t.length())
        {
            return false;
        }

        char[] freq1=new char[128];
        char[] freq2=new char[128];

        char[] sArr=s.toCharArray();
        char[] tArr=t.toCharArray();
        for(int i=0;i<n;i++)
        {
            if(freq1[sArr[i]]==0)
            {
                if(freq2[tArr[i]]!=0)
                {
                    return false;
                }
                freq1[sArr[i]]=tArr[i];
                freq2[tArr[i]]=sArr[i];
            }
            else
            {
                if(freq1[sArr[i]]!=tArr[i])
                {
                    return false;
                }
            }
        }
        return true;
    }
}
