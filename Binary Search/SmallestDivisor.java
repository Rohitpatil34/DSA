public class SmallestDivisor{
    public static int solution(int[]nums, int threshold){
        int low =1;
        int high = 0;

        // find max high
        for(int i=0;i<nums.length;i++){
            high = Math.max(high.nums[i]);
        }

        while(low<=high){
           int mid = low+(high-low)/2;
           int sum =0;
           for(int i=0;i<nums.length;i++){
            sum += (nums[i]+mid-1)/mid;
           }

           // check sum is less than or equal to threshold if yes then high = mid-1 else low = mid+1;
           if(sum<=threshold){
            high = mid-1;
           }
           else{
            low = mid+1;
           }

        }
        return low;
    }

    public static void main(String[] args) {
        int []nums={1,2,3,4,5};
        int threshold = 8;
        System.out.println(solution(nums,threshold));
    }
}