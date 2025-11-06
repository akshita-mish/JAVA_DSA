package Bit_Manipulation;

public class Single_Number_3 {

    //suppose we have an array [2,2,3,3,4,5,5,7,8,8] find [3,7] in increasing order
    public static int[] singleNumber(int arr[]){
        int n=arr.length;
        int xor=0;
        for(int i=0;i<n;i++){
            xor=xor^arr[i];
        }
        int rsb= (xor&(xor-1))^xor; //right most set bit we need to find
        int xor1=0,xor2=0;
        for(int i=0;i<n;i++){
            if((arr[i]&rsb)!=0){
                xor1=xor1^arr[i];
            }else{
                xor2=xor2^arr[i];
            }
        }
        if(xor1<xor2) return new int[]{xor1,xor2};
        return new int[]{xor2,xor1};
    }
    public static void main(String[] args) {
    int arr[]={2,2,3,3,9,5,5,7,8,8};
    int[] res=Single_Number_3.singleNumber(arr);
        System.out.println(res[0]);
        System.out.println(res[1]);
    }
}
