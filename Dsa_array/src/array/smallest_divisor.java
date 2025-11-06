package array;

import java.util.Arrays;

public class smallest_divisor {

 public static int smallest_divisor(int [] arr,int k){
     Arrays.sort(arr);
     int max=arr[arr.length-1];
     int min=Integer.MAX_VALUE;
     for(int n=1;n<=max;n++) {
         int sum=0;
         for (int i = 0; i < arr.length; i++) {
             int q = (int) Math.ceil((double)arr[i]/n);
             sum += q;
         }
         if(sum<=k ){
             min=n;
             break;
         }
     }
     return min;
 }

    public static void main(String[] args) {
       int [] arr={1,2,5,9};

        int res= smallest_divisor.smallest_divisor(arr,6);
        System.out.println(res);
    }



}
