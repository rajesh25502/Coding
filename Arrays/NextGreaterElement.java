package Arrays;

/*
Given a positive integer n, find the smallest integer which has exactly the same digits
existing in the integer n and is greater in value than n. If no such positive integer exists,
return -1.

Note that the returned integer should fit in 32-bit integer,
if there is a valid answer but it does not fit in 32-bit integer, return -1.
*/
class NextGreaterElement
{
    public static void main(String[] args)
    {

        System.out.println(nextGreaterElement(76512376));
    }
    public static int nextGreaterElement(int n) {
        int m=n;
        int d=0;
        while(m>0){
            d++;
            m=m/10;
        }
        int[] a=new int[d];
        m=n;
        for(int i=d-1;i>=0;i--){
            a[i]=m%10;
            m=m/10;
        }
        int idx=-1;
        for(int i=d-2;i>=0;i--){
            if(a[i]<a[i+1]){
                idx=i;
                break;
            }
        }
        if(idx==-1)
            return -1;
        for(int i=d-1;i>idx;i--){
            if(a[i]>a[idx]){
                swap(a,i,idx);
                break;
            }
        }
        int p=idx+1;int q=d-1;
        while(p<q){
            swap(a,p,q);
            p++;
            q--;
        }
        long res=0;
        for(int i=0;i<d;i++){
            res=(res*10)+a[i];
        }
        if(res>(long)Integer.MAX_VALUE)
            return -1;
        return (int)res;
    }
    public static void swap(int[] a,int i,int j){
        int t=a[i];
        a[i]=a[j];
        a[j]=t;
    }
}