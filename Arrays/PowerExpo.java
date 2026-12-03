package Arrays;

import java.lang.*;
public class PowerExpo
{
    static long ans=1;
    public static void fun()
    {
        int x=-9;
        int n=3;
        System.out.println(power(n,x));
        System.out.println(Math.pow(n,x));
    }
    static long power(int n,int x)
    {
        while(x>0)
        {
            if(x%2==1)
            {
                ans*=n;
            }
            n=n*n;
            x=x/2;
        }
        return ans;
    }
}