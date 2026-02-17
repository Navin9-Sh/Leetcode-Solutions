class Solution {
    static List<List<Integer>> arr;

    public void helper(int i, int[] nums, ArrayList<Integer> ans) {
        if (i == nums.length) {
            ArrayList<Integer> list = new ArrayList<>();
            for(int j=0;j<ans.size();j++){
                list.add(ans.get(j));
            }
            arr.add(list);
            return;
        }
        ans.add(nums[i]);
        helper(i + 1, nums, ans); //take
        //backtrack(remove last added)
        ans.remove(ans.size()-1); //as hum kuch bhej rhe hai just upr so bhejne ke baad hum remove bhi kr rhe hai taaki jab return ho to normally ho ,remove ni krenge to ans  `                                   add ho ho kr aayega aur wrong ho jyega fir
        helper(i + 1, nums, ans); //not take
         
    }

    public List<List<Integer>> subsets(int[] nums) {
        arr = new ArrayList<>();
        ArrayList<Integer> ans = new ArrayList<>();
        helper(0, nums, ans);
        return arr;
    }
}