/*78. Subsets
Given an integer array nums of unique elements, return all possible subsets (the power set).
The solution set must not contain duplicate subsets. Return the solution in any order.
Example 1: Input: nums = [1,2,3]  ,  Output: [[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]
Example 2: Input: nums = [0]  ,  Output: [[],[0]]
Constraints:
1 <= nums.length <= 10
-10 <= nums[i] <= 10
All the numbers of nums are unique. */
package RecursionAndBacktracking.Backtracking;
import java.util.*;
public class P07_Subsets {
    List<List<Integer>> res=new ArrayList<>();
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<nums.length;i++){
            nums[i]=sc.nextInt();
        }
        List<Integer> ans=new ArrayList<>();
        
        P07_Subsets obj=new P07_Subsets();
        obj.fun(nums,ans,0);
        for(List<Integer> i:obj.res){
            System.out.println(i);
        }        
    }
    void fun(int[] nums,List<Integer> ans,int i){
        if(i==nums.length){
            res.add(new ArrayList<>(ans));
            return;
        }

        ans.add(nums[i]);
        fun(nums, ans,i+1);
        ans.remove(ans.size()-1);
        fun(nums, ans,i+1);
        
    }
}
// Time Complexity: O(n * 2^n)
// Space Complexity: O(n) auxiliary space (recursion stack and current list), excluding the output list.
// Where n = nums.length.