package array;

public class max_sum_of_two_subarray {
    public static void arr(int[] arr){
        int start=-1,end=-1,beg=-1;
        int sum=0;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(sum==0){
                start=i;
            }
            sum+=arr[i];
            if(sum<0){
                sum=0;
            }
            if(sum>max){
                max=sum;
                beg=start;
                end=i;
            }
        }
        for(int i=beg;i<=end;i++){
            System.out.print(arr[i]+" ");
        }
    }

    public static void main(String[] args) {
        int arr[]={-2, -3, -7, -2, -10, -4};
        arr(arr);
    }
}
