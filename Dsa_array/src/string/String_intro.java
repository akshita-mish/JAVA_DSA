package string;

import java.util.Arrays;

public class String_intro {
    public static void main(String[] args) {
        //creation of sting
        String str = "hello java , how are you doing ?";//string literals
        String str1 = new String("hello java");//object in heap

        //checks fo equality
        //System.out.println(str==str1);
        //System.out.println(str.equals(str1));
        //char array to String
//        char[] arr={'a','k','s','h','i','t','a'};
//        String s=String.valueOf(arr);
//        System.out.println(s);
//        char[] srr=s.toCharArray();
        //for(int i=0;i<srr.length;i++){
//            System.out.print(srr[i]);
//        }
     String[] spli=str.split(" ");
        System.out.println(Arrays.toString(spli));
        String s2="a good   example";
        char[] ch=s2.toCharArray();
        for(int i=(ch.length-1);i>=0;i++){
            System.out.print(ch[i]);
        }


    }
}