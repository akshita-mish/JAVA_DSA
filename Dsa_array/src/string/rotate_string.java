package string;

public class rotate_string {
    public static boolean rotate_string(String s,String goal)
    {  char [] ch=s.toCharArray();

        for(int i=0;i<ch.length;i++){
              char temp=ch[0];
            for(int j=0;j<ch.length-1;j++){
                ch[j]=ch[j+1];
            }
            ch[ch.length-1]=temp;
            String s1 = new String(ch);

            if(s1.equals(goal)){
                return true;
            }
        }
        return false;


    }

    public static void main(String[] args) {
        boolean res=rotate_string("abcde", "cdeab");
        System.out.println(res);
    }
}
