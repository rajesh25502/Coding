package Arrays;

class MinimumCoins
{

    public static void main(String args[])
    {
        int n=48;
        int arr[]={5,2,1};
        int noOfCoins=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==1)
            {
                break;
            }
            if(n/arr[i]>0)
            {
                noOfCoins+=n/arr[i];
                n%=arr[i];
            }
        }
        
        
        // if(n/5>0)
        // {
        //     noOfCoins+=n/5;
        //     n%=5;
        // }
        // if(n/2>0)
        // {
        //     noOfCoins+=n/2;
        //     n%=2;
        // }
        noOfCoins+=n;
        System.out.println(" Minimum coins : "+noOfCoins);
    }
}