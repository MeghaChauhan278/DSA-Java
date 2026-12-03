/*40. Combination Sum II
Given a collection of candidate numbers (candidates) and a target number (target), find all unique 
combinations in candidates where the candidate numbers sum to target.
Each number in candidates may only be used once in the combination.
Note: The solution set must not contain duplicate combinations.
Example 1: Input: candidates = [10,1,2,7,6,1,5], target = 8
Output: [[1,1,6],[1,2,5],[1,7],[2,6]]
Constraints:
1 <= candidates.length <= 100
1 <= candidates[i] <= 50
1 <= target <= 30 */
package RecursionAndBacktracking.Backtracking;

import java.lang.reflect.Array;
import java.util.*;
public class P05_CombinationSumII {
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
        Arrays.sort(candidates);

        P05_CombinationSumII obj=new P05_CombinationSumII();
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
            if(i>index && candidates[i]==candidates[i-1]) continue;
            
            ans.add(candidates[i]);
            sum+=candidates[i];

            fun(candidates, ans, target, i+1, sum);

            sum-=candidates[i];
            ans.remove(ans.size()-1);
        }
    }
}
// Time Complexity: O(n * 2^n)
// Space Complexity: O(n) auxiliary space (recursion stack and current list), excluding the output list.
// Where n = candidates.length.