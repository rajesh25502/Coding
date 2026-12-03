package Arrays;

import java.util.*;
public class PrimeFactors
{
    public static void fun()
    {
        //To print all the prime factors of a number
        List<Integer> list=new ArrayList<>();

        int n=16;
        for(int i=2;i*i<=n;i++)
        {
            if(n%i==0)
            {
                list.add(i);
                while(n%i==0) 
                {
                    n=n/i;
                }
            }
        }
        if(n!=1)
            list.add(n);
        
        System.out.println(list);
    }
}