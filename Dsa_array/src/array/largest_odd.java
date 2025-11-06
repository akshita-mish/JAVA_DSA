package array;

public class largest_odd {
    public static void main(String[] args) {
        String num="35427";
        String new_num="";
        for(int i=0;i<num.length();i++){
            int n=num.charAt(i)-'0';
            if(n%2!=0){
                new_num+=n;
            }

        }
        System.out.println(new_num);
    }
}
