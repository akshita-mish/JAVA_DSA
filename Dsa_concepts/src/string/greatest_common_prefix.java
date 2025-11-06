package string;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class greatest_common_prefix {
    public static void frequencySort(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        List<Integer> list = map.entrySet().stream().
                sorted((e1, e2) -> e1.getValue().compareTo(e2.getValue())).map(Map.Entry::getKey).collect(Collectors.toList());

//    int[] arr=new int[list.size()];
//    int j=0;
//        for(int i:list){
//        arr[j]=i;
//        j++;
//    }
//        return arr;

    }

    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 2, 2, 3};
        greatest_common_prefix.frequencySort(arr);

    }
}
