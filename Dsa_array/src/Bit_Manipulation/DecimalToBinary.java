package Bit_Manipulation;

public class DecimalToBinary {
    public static void DeciToBin(int n){
        String ans="";

        while(n!=0){
            int r=n%2;
            ans+=r;
            n=n/2;
        }
        StringBuilder sb=new StringBuilder(ans);
        String str=sb.reverse().toString();
        int num=Integer.parseInt(str);
        System.out.println(num);
    }
    public static void BinToDeci(int n){
        String str=Integer.toString(n);
        int length=str.length();
        int  j=length-1;
        int ans=0;
        for(int i=0;i<length;i++){
            int dig=str.charAt(j)-'0';
            ans=(int)((Math.pow(2,i)*dig)+ans);
            j--;
        }
        System.out.println(ans);
    }
    public static void OnesComplement(int n){
        String str=Integer.toString(n);
        int i=0;
        StringBuilder sb= new StringBuilder(str);

         while( i<sb.length()){
             if(sb.charAt(i)=='0') {
                sb.setCharAt(i,'1');
             }else{
                sb.setCharAt(i,'0');
             }
             i++;
         }
        System.out.println(sb.toString());
    }
    public static int AndOperator(int n1,int n2){
        return  n1&n2;
    }
    public static int OrOperator(int n1,int n2){
        return  n1|n2;
    }
    public static int NotOperator(int n){
        return ~n;
    }

    public static void main(String[] args) {String ans="";
        int res=DecimalToBinary.NotOperator(11);
        System.out.println(res);
    }
}
