public class Kokoeatingbananas{
    public static boolean canFinish(int[]nums, int speed , int h){
        long hours =0;
        for(int i:nums){
            hours += (i+speed-1)/speed;
        }
        if(hours>h){
            return false;
        }
        return hours<=h;
    }
    public static int solution(int []nums, int h){
        int low =1;
        int high = 0;
        for(int i:nums){
            high = Math.max(high,i);
        }

        while(low<=high){
            int mid = low+(high-low)/2;
            if(canFinish(nums,mid,h)){
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return low;
    }
    public static void main(String[] args) {
        Kokoeatingbananas keb = new Kokoeatingbananas();
        int[]nums = {7,15,6,3};
        System.out.println(keb.solution(nums,8));
    }
}