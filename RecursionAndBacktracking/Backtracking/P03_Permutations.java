/*46. Permutations
Given an array nums of distinct integers, return all the possible permutations. 
You can return the answer in any order.
Example 1: Input: nums = [1,2,3]  ,  Output: [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
Example 2: Input: nums = [0,1]  ,  Output: [[0,1],[1,0]]
Example 3: Input: nums = [1]  ,  Output: [[1]]
Constraints:
1 <= nums.length <= 6
-10 <= nums[i] <= 10
All the integers of nums are unique. */
package RecursionAndBacktracking.Backtracking;
import java.util.*;
public class P03_Permutations {
    List<List<Integer>> res=new ArrayList<>();
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        List<Integer> ans=new ArrayList<>();
        int n=sc.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        P03_Permutations obj = new P03_Permutations();
        obj.fun(nums,ans);

        for(List<Integer> i:obj.res){
            System.out.println(i);
        }
    }
    void fun(int[] nums, List<Integer> ans){
        if(ans.size()==nums.length){
            res.add(new ArrayList<>(ans));
            return ;
        }
        for(int i=0;i<nums.length;i++){
            if(ans.contains(nums[i])) continue;
            ans.add(nums[i]);
            fun(nums, ans);
            ans.remove(ans.size()-1);
        }
    }
}
// Time Complexity: O(n * n!)
// - There are n! possible permutations.
// - For each permutation, copying the list takes O(n).
// - ans.contains() takes O(n), which is also within the same bound.
// Space Complexity: O(n * n!) for storing all permutations.
// Auxiliary Space: O(n) for the recursion stack and the current list.
// Where n = nums.length.