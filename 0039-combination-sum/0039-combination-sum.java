import java.util.*;

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(0, candidates, target, new ArrayList<>(), ans);
        return ans;
    }

    void solve(int i, int[] arr, int target,
               List<Integer> list, List<List<Integer>> ans) {

        if (target == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }

        if (i == arr.length || target < 0) {
            return;
        }

        // Pick element
        if (arr[i] <= target) {
            list.add(arr[i]);
            solve(i, arr, target - arr[i], list, ans);
            list.remove(list.size() - 1);
        }

        // Not pick element
        solve(i + 1, arr, target, list, ans);
    }
}