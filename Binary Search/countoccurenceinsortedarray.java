public class countoccurenceinsortedarray{
    public static int solution(int nums[],int target){
        // find lower bound 
        int low =0;
        int high = nums.length-1;
        int lowerbound = nums.length;
        
        while(low<=high){
            int mid = low+(high-low)/2;
            if(nums[mid]>=target){
                lowerbound = mid;
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }

        // return 0 if lowerbound is out from array or lower bound is not equal to target
        if(lowerbound==nums.length || nums[lowerbound] != target){
            return 0;
        }

        // find upper bound 
        low =0;
        high = nums.length-1;
        int upperbound = nums.length;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(nums[mid]>target){
                upperbound = mid;
                 high = mid-1;
            }
            else{
               low = mid+1;
            }
        }

        // return sub of upperbound and lowerbound
        int ans =0;
        ans = upperbound-lowerbound;
        return ans;
    }

    public static void main(String[] args) {
        int nums[]={0,0,1,1,1,2,3};
        System.out.println(solution(nums,1));
    }
}