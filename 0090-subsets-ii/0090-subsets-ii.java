import java.util.*;

class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        Arrays.sort(nums);

        int n = nums.length;

        List<List<Integer>> result = new ArrayList<>();

        result.add(new ArrayList<>());

        for (int i = 0; i < n; i++) {

            List<List<Integer>> temp = new ArrayList<>(result);

            for (int j = 0; j < temp.size(); j++) {

                List<Integer> ls = new ArrayList<>(temp.get(j));

                ls.add(nums[i]);

                result.add(ls);
            }
        }

        Set<List<Integer>> set = new HashSet<>(result);

        return new ArrayList<>(set);
    }
}