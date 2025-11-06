package Bit_Manipulation;

public class countSetBit {
    public static int countBit(int n){
        int count=0;
        while(n!=0){
            if((n&1)==1){
                count++;
            }
           n = n>>1;
        }
        return count;
    }
    public static String OddEven(int n){
        if((n&1)==1){
            return "ODD";
        }
        return "EVEN";
    }
    // check if bit is set or not
    public static boolean SetBit(int n,int i){
       int mask=1<<i; // left shit the 1 to i times
       if((n&mask)!=0) {
           return true;
       }
       return false;

    }
    public static int bit(int n){
        return (n-1)&1;
    }
    public static void main(String[] args) {
        int  res=countSetBit.bit(10);
        System.out.println(res);

    }
}
