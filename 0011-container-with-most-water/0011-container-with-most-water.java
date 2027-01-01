class Solution {
    public int maxArea(int[] height) {
        if(height.length==0){
            return 0;
        }
        int max=0;
        int i=0,j=height.length-1;
        while(i<j){
            if(Math.min(height[i],height[j])*(j-i)>max){
                max=Math.min(height[i],height[j])*(j-i);
                System.out.println(max);
            }
            if(height[i]>height[j]){
                j--;                
            }
            else{
                i++;
            }
            
        }
        return max;

        
    }
}