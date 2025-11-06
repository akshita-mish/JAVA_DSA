package Bit_Manipulation;

public class XorInRange {
  public static int xorRange(int l,int r){
      int xor=0;
      for(int i=l;i<=r;i++){
          xor=xor^i;
      }
      return xor;
  }

  //optimized way
    public static int range(int n){
      if (n%4==1) return 1;
      if(n%4==2) return n+1;
      if (n%4==3) return 0;
      return  n;

    }
    public static int xorOptimized(int l ,int r){
      return XorInRange.range(l-1)^XorInRange.range(r);

    }
    public static void main(String[] args) {
        int res=XorInRange.xorOptimized(4,10);
        System.out.println(res);
    }
}
