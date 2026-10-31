public class SingleElementinsortedarray{

    public static int solution(int[]nums){
        int low =0;
        int high = nums.length-1;
        while(low<high){
            int mid = low +(high-low)/2;
            // check if mid is odd , if not decrement by 1 to make it even
            if(mid % 2 != 0){
                mid = mid-1;
            }
            // check if nums[mid]==nums[mid+1] 
            // if yes then low = mid+2;
            if(nums[mid]==nums[mid+1]){
                low = mid+2;
            }
            // if not then high = mid-1
            else{
                high = mid-1;
            }
        }
        return nums[low];
    }

    public static void main(String[] args) {
        int[]nums ={1,1,2,2,3,3,4,5,5,6,6};
        System.out.println(solution(nums));
    }
}