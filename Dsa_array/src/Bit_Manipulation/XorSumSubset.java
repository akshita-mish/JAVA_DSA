package Bit_Manipulation;

public class XorSumSubset {
    public static int subsetXORSum(int[] nums) {
        int xor1 = 0;
        int n = nums.length;
        int subset = 1 << n;
        for (int num = 0; num < subset; num++) {
            int xor = 0;
            for (int i = 0; i < n; i++) {
                if ((num & (1 << i)) != 0) {
                    xor = xor ^ nums[i];
                    System.out.println(xor);
                }
            }
            xor1 = xor1 + xor;
        }
        return (xor1);
    }

        public static void main (String[]args){
        int[] nums ={1,3};
        int res=XorSumSubset.subsetXORSum(nums);
            System.out.println(res);

        }
    }

