class Solution {
    public int[] twoSum(int[] numbers, int target) {
        Map<Integer, Integer> mp=new HashMap<>();
        for(int i=0;i<numbers.length;i++){
            int complement=target-numbers[i];
            if(mp.containsKey(complement)){
                int[] ans=new int[2];
                ans[0]=mp.get(complement);
                ans[1]=i+1;
                return ans;
            }
            else{
                mp.put(numbers[i],i+1);
            }
        }
        return null;
    }
}