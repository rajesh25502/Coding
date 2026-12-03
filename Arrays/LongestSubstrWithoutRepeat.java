package Arrays;

import java.lang.*;
public class LongestSubstrWithoutRepeat
{
    public static void main(String[] args)
    {
        String str="abcdzabcdefdbvcghrdt";
        //String str="abcdefghijklmnopiqrstuvwxyz";
        maxConsctvOnesWithAtmostKZeros();
        int[] arr=new int[26];
        int maxLength=0;
        int l=0,r=0;

        int lr=0,rr=0;
        for(int i=0;i<str.length();i++)
        {
            
            int c=str.charAt(i)-'a';
            if(arr[c]!=0)
            {
                
                while(!(str.charAt(l)==str.charAt(i)))
                {
                    arr[str.charAt(l)-'a']=0;
                    l++;
                }
                arr[str.charAt(l)-'a']=0;
                l++;
            }
            if(arr[c]==0)
            {
                arr[c]=1;
                if(maxLength<(r-l+1))
                {
                    maxLength=r-l+1;
                    lr=l;
                    rr=r;
                }
                r++;
            }
        }
        System.out.println(maxLength);
        System.out.println(str.substring(lr,rr+1));
    }
    static void maxConsctvOnesWithAtmostKZeros()
    {
        //int[] arr={1,1,1,0,0,0,1,1,1,1,0};
        int k=2;
        int[] arr={1,1,1,0,0,1,1,0,1,1,1,1,1,1,1,1,0,1,1,1,1};
        int zeros=0;
        int maxlen=0,len=0;
        int l=0,r=0;
        while(r<arr.length)
        {
            if(arr[r]==0)
            {
                zeros++;
            }
            if(zeros>k)
            {
                if(arr[l]==0)
                    zeros--;
                l++;
            }
            if(zeros<=k)
            {
                //len=r-l+1;
                maxlen=Math.max(r-l+1,maxlen);
            }
            r++;
        }

         System.out.println("max length of ones : "+maxlen);
    }
}