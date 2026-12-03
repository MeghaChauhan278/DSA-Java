/*39. Combination Sum
Given an array of distinct integers candidates and a target integer target, return a list of 
all unique combinations of candidates where the chosen numbers sum to target. You may return 
the combinations in any order.
The same number may be chosen from candidates an unlimited number of times. Two combinations 
are unique if the frequency of at least one of the chosen numbers is different.
The test cases are generated such that the number of unique combinations that sum up to target 
is less than 150 combinations for the given input.
Example 1: Input: candidates = [2,3,6,7], target = 7 , Output: [[2,2,3],[7]]
Constraints:
1 <= candidates.length <= 30
2 <= candidates[i] <= 40
All elements of candidates are distinct.
1 <= target <= 40 */
package RecursionAndBacktracking.Backtracking;
import java.util.*;;
public class P04_CombinationSum {
    List<List<Integer>> res=new ArrayList<>();
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        List<Integer> ans=new ArrayList<>();
        int n=sc.nextInt();
        int[] candidates=new int[n];
        for(int i=0;i<candidates.length;i++){
            candidates[i]=sc.nextInt();
        }
        int target=sc.nextInt();
        P04_CombinationSum obj=new P04_CombinationSum();
        obj.fun(candidates, ans, target, 0, 0);;
        for(List<Integer> i:obj.res){
            System.out.println(i);
        }
    }
    void fun(int[] candidates,List<Integer> ans,int target, int index,int sum){
        if(sum==target){
            res.add(new ArrayList<>(ans));
            return ;
        }
        if(sum>target){
            return ;
        }
        for(int i=index;i<candidates.length;i++){
            ans.add(candidates[i]);
            sum+=candidates[i];
            fun(candidates, ans, target, i, sum);// i bcoz we can take same element multiple time
            sum-=candidates[i];
            ans.remove(ans.size()-1);
        }
    }
}
// Time Complexity: O(n * 2^(T/m))
// Space Complexity: O(T/m) auxiliary space, excluding the output list.
// Where n = number of candidates, T = target, and m = minimum candidate value.