class Solution {
    private void find(int inc,int arr[],List<List<Integer>> ans,List<Integer> ds){

        ans.add(new ArrayList<>(ds));

        for(int i = inc ; i < arr.length; i++){
            if(i !=inc && arr[i] == arr[i-1]) 
                continue;
            
            ds.add(arr[i]);

            find(i+1,arr,ans,ds); 

            ds.remove(ds.size() - 1);
        }
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans =  new ArrayList<>();
        find(0,nums,ans, new ArrayList<>());

    return ans;
    }
}