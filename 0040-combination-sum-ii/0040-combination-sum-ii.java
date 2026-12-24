class Solution {
     private void  find(int i,int arr[],int target,List<List<Integer>> ans, ArrayList<Integer> ds){
            if(target == 0){
    
                ans.add(new ArrayList<>(ds));
                return;
            }
        
        for(int j  = i;j < arr.length; j++){
            if(j > i && arr[j] == arr[j-1]){
                continue;
            }
            if(arr[j] > target){
                break;
            }

            ds.add(arr[j]);
            find(j+1,arr,target-arr[j],ans,ds);
            ds.remove(ds.size()-1);
        }
        
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        Arrays.sort(candidates);

        List<List<Integer>> ans = new ArrayList<>();
        find(0,candidates,target,ans,new ArrayList<>());

    return ans;   
    }
}