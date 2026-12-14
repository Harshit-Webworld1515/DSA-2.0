public class ProductExceptSelf {
    public int[] productExceptSelf(int[] nums) {
        if (nums.length == 1) {
            return nums;
        }
        int[] prodL = new int[nums.length];
        int val = 1;
        for (int i = 0; i < nums.length; i++) {
            val *= nums[i];
            prodL[i] = val;
        }
        int[] prodR = new int[nums.length];
        int value = 1;
        for (int i = nums.length - 1; i >= 0; i--) {
            value *= nums[i];
            prodR[i] = value;
        }
        int[] result = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            if (i == 0) {
                result[i] = prodR[i + 1];
                continue;
            }
            if (i == nums.length - 1) {
                result[nums.length - 1] = prodL[nums.length - 2];
                continue;
            }
            result[i] = prodL[i - 1] * prodR[i + 1];
        }
        return result;
    }

    public int[] BruteproductExceptSelf(int[] nums) {
        int[] product = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            int val = 1;
            for (int j = 0; j < nums.length; j++) {
                if (i == j) {
                    continue;
                } else {
                    val *= nums[j];
                }
            }
            product[i] = val;
        }
        return product;

    }

}
