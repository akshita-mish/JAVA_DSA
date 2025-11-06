package array;

public class median_of_array {
    public static double median_sorted_array(int arr1[],int arr2[]){
        int[] arr=new int[arr1.length+arr2.length];
        int i=0,j=0,k=0;
        while(i<arr1.length && j<arr2.length){
            if(arr1[i]<arr2[j]){
                arr[k++]=arr1[i++];


            }else{
                arr[k++]=arr2[j++];
            }
        }
        while(i<arr1.length){
            arr[k++]=arr1[i++];
        }
        while(j<arr2.length){
            arr[k++]=arr2[j++];
        }
        int low=0;
        int high=arr.length-1;
        int mid=low+(high-low)/2;
        if(arr.length%2==0){
            while(low<high){
                low=mid;
                high=mid+1;
                return (double) (arr[low]+arr[high])/2;
            }
        }
        return (double) arr[mid];

    }

    public static void main(String[] args) {
        int[] arr1= {2, 4};
        int[] arr2={ 3};
        double res= median_of_array.median_sorted_array(arr1,arr2);
        System.out.println(res);
    }
}
