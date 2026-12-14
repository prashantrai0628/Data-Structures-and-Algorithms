class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        Set<List<Integer>> ans = new HashSet<>();
        Arrays.sort(nums);
        


        for( int i=0; i <nums.length-2; i++){

            int j=i+1; int k = nums.length-1;

            while( j<k){
                List<Integer> num = new ArrayList<>();
                if((nums[i]+nums[j]+nums[k])<0){
                    j++;
                }
                else if((nums[i]+nums[j]+nums[k])>0){
                    k--;
                }else{

                    num.add(nums[i]);
                    num.add(nums[j]);
                    num.add(nums[k]);
                    j++;
                    k--;

                    ans.add(num);

                }

            }
        }

        return new ArrayList<>( ans);
        
    }
}