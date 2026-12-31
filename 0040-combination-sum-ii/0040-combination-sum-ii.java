class Solution {
    public void findCombo(int i,int curSum,int target,List<Integer> temp,
    int[] candidates,List<List<Integer>> res){
        int n=candidates.length;
        if(curSum==target){
            res.add(new ArrayList<>(temp));
            return ;
        }else if(i==n || curSum>target)
            return ;
        
        temp.add(candidates[i]);
        findCombo(i+1,curSum+candidates[i],target,temp,candidates,res);
        temp.remove(temp.size()-1);
        while(i+1<n && candidates[i]==candidates[i+1])
            i++;
        findCombo(i+1,curSum,target,temp,candidates,res);
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res=new ArrayList<>();
        List<Integer> temp=new LinkedList<>();
        Arrays.sort(candidates);
        findCombo(0,0,target,temp,candidates,res);
        return res;
    }
}