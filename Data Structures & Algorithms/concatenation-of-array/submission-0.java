class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;

        int ans[]=new int[2*n];
        int pos=0;
        for(int i=0;i<n;i++){
            ans[i]=nums[i];
            pos++;
        }
        for(int i=0;i<n;i++){
            ans[pos++]=nums[i];

        }
        return ans;
        
    }
}