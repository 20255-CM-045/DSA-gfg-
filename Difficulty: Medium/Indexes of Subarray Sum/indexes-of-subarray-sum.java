


class Solution {
    static ArrayList<Integer> subarraySum(int[] arr, int target) {
        // code here
        int left=0;
        int right=0;
        int sum=0;
        ArrayList<Integer> result=new ArrayList<>();
        for(right=0;right<arr.length;right++){
            sum+=arr[right];
            while(sum>=target){
                if(sum==target){
                    result.add(left+1);
                    result.add(right+1);
                    return result;
                    
                }else{
                    sum-=arr[left++];
                }
                
            }
            
        }
        result.add(-1);
        return result;
    }
}
