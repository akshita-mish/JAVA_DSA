public class revision {
    public static int sec(int [] arr){
    int max=arr[0];
    int sec_max=-1;
       for(int i=1;i<arr.length;i++){
        max=Math.max(max,arr[i]);
    }
        for(int i=0;i<arr.length;i++){
        if(arr[i]!=max){
            if(sec_max<arr[i] ){
                sec_max=arr[i];
            }
        }
    }
        return sec_max;
}

    public static void main(String[] args) {
        int arr[]={10,10,10};
        System.out.println(revision.sec(arr));
        System.out.println("hello"+10+20);
    }

}
