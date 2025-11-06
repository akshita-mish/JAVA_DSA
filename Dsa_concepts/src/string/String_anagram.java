package string;

import java.util.Arrays;

public class String_anagram {
    public static boolean Anagram(String s, String t){
        char [] ch1=s.toCharArray();
        char[] ch2=t.toCharArray();
        Arrays.sort(ch1);
        Arrays.sort(ch2);
        String s1=String.valueOf(ch1);
        String s2=String.valueOf(ch2);
        return s1.equals(s2);


    }

    public static void main(String[] args) {
        boolean res=Anagram("rat","rati");
        System.out.println(res);

    }
}
