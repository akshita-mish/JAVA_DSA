package array;

public class second_largest {
    public static int second_lar(int[] arr){
        int max=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        int sec_larg=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>sec_larg && arr[i]!=max){
                sec_larg=arr[i];
            }
        }
        return sec_larg;
    }
    //more optimized way
    public static int second_larg1(int [] arr){
        int max=Integer.MIN_VALUE;
        int count=0;
        int sec_max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){

                sec_max=max;
                max=arr[i];
            }else if(arr[i]>sec_max && arr[i]!=max){
                sec_max=arr[i];// if you want to find the sec_max;
                count=i; // if you want to find the indexs
            }
        }
        return count; // finding the index
    }
    //second minimum element
    public static int second_min(int arr[]){
        int min=Integer.MAX_VALUE;
        int sec_min=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){

                sec_min=min;
                min=arr[i];
            }else if(arr[i]<sec_min && arr[i]!=min){
                sec_min=arr[i];
            }
        }
        return sec_min;
    }

    public static void main(String[] args) {
        int[] arr={2,8,7,6,1,5};
        int res= second_larg1(arr);
        System.out.println(res);
    }
}
