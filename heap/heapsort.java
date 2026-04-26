public class heapsort {
    public static void heapify(int arr[],int i,int size)
    {
        int left=2*i+1;
        int right=2*i+2;
        int max=i;
        if(left<size&&arr[left]>arr[max])
        {
            max=left;
        }
        if(right<size&&arr[right]>arr[max])
        {
            max=right;
        }
        if(i!=max)
        {
            int temp=arr[i];
            arr[i]=arr[max];
            arr[max]=temp;
            heapify(arr, max, size);
        }
    }
    public static void heaapsort(int arr[])
    {
        //step 1 build a max heap
        int n=arr.length;
        for(int i=n/2;i>=0;i--)
        {
            heapify(arr,i,n);
        }
        //step2 push the largest element at the last
        for(int i=n-1;i>=0;i--)
        {
            int temp=arr[0];
            arr[0]=arr[i];
            arr[i]=temp;
            heapify(arr,0,i);
        }
    }
    public static void main(String args[])
    {
        int arr[]={1,2,9,8,7,6};
        heaapsort(arr);
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]);
        }
    }
}
