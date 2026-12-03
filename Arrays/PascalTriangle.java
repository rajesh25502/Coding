package Arrays;

import java.lang.*;
import java.util.*;
class PascalTriangle
{
    public static void fun()
    {
        System.out.println("Enter the value for N");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        List<List<Integer>> list=generate(n);
        System.out.println(String.valueOf(list));
    }
    public static List<List<Integer>> generate(int numRows) {
        List<List<Integer>> result=new ArrayList<>();
        List<Integer> list=new ArrayList<>();
        list.add(1);
        result.add(list);
        for(int i=1;i<numRows;i++)
        {
            List<Integer> ans=new ArrayList<>();
            ans.add(1);
            int temp=i;
            long val=1;
            for(int j=1;j<=i;j++)
            {
                val*=temp;
                val/=j;
                ans.add((int)val);
                temp--;
            }
            result.add(ans);
        }
        return result;
    }
}