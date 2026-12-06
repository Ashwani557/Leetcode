class Solution {
    public long maxAlternatingSum(int[] nums) {
        int n = nums.length;
        long []arr = new long[n];
        for(int i =0;i<arr.length;i++){
            arr[i]=(long)nums[i]*nums[i];
        }
        Arrays.sort(arr);
        long even =0;
        long odd = 0;
        for(int i =0;i<n;i++){
            if(i <n/2 ){
                odd+=arr[i];
            }else{
                even+=arr[i];
            }
        }return even - odd;


        
        
    }
}