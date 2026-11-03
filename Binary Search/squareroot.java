public class squareroot{
    public static int solution(int nums){
        int low =0;
        int high = nums;
        int ans = Integer.MIN_VALUE;
        while(low<=high){
            int mid = (high+low)/2;
            if(mid*mid<=nums){
                ans = mid;
                low = mid+1;
            }
            else{
                high = mid-1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int nums=28;
        System.out.println(solution(nums));
    }
}