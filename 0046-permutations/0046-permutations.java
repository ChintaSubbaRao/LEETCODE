class Solution {
    private void find(int arr[], List<List<Integer>> ans,List<Integer> ds,boolean freq[]){
        if(ds.size() == arr.length){
            ans.add(new ArrayList<>(ds));
            return;
        }

        for(int i = 0; i < arr.length; i++){
            if(!freq[i]){
             ds.add(arr[i]);
            freq[i] = true;
            find(arr,ans,ds,freq);
            ds.remove(ds.size() - 1);
            freq[i] = false;
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        
        List<List<Integer>> ans = new ArrayList<>();
        boolean freq[]  = new boolean[nums.length];
        find(nums,ans,new ArrayList<>(),freq);

    return ans;
    }
}