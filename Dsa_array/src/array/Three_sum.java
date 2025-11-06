package array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Three_sum {
    public static List<List<Integer>> three_sum(int arr[]) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(arr);
        for(int i=0;i<arr.length;i++){
            int left=i+1;
            int right=arr.length-1;
            while(left<right && left<arr.length && right>0){
                List<Integer>li=new ArrayList<>();
                if(arr[left]+arr[right]+arr[i]==0){
                    li.add(arr[left]);
                    li.add(arr[right]);
                    li.add(arr[i]);
                    if(!ans.contains(li)){
                        ans.add(li);
                    }
                    left++;
                    right--;

                }else if((arr[left]+arr[right]+arr[i])<0){
                    left++;
                }else{
                    right--;
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int arr[]={-1,0,1,2,-1,-4};
        List<List<Integer>> ans=Three_sum.three_sum(arr);
       for(List<Integer> tro:ans){
           for(Integer trio:tro){
               System.out.print(trio+" ");
           }
           System.out.println();
       }

    }
}
