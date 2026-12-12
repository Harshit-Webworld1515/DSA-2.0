import java.util.Arrays;
//Brute force approach
public class Nextpermutation {
    public void nextPermutation(int[] nums) {
        int n=nums.length-1;
        int index=-1;
        int val=-1;
        for(int i=n;i>=0;i--){
            if(i==0){
                Arrays.sort(nums);
                return;
            }
            if(nums[i]>nums[i-1]){
                 val=nums[i-1];
                index=i;
                break;
            }

        }
        int greater = Integer.MAX_VALUE;
        int pos=-1;
        for(int j= index;j<=n ; j++){
            if(val<nums[j]&&nums[j]<greater){
                greater=nums[j];
                pos=j;
            }
        }
        nums[pos]=val;
        nums[index-1]=greater;
        Arrays.sort(nums,index,n+1);
    }
}
