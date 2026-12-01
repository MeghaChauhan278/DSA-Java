/*22. Generate Parentheses
Given n pairs of parentheses, write a function to generate all combinations of well-formed parentheses.
Example 1: Input: n = 3  ,  Output: ["((()))","(()())","(())()","()(())","()()()"]
Example 2: Input: n = 1  ,  Output: ["()"]
Constraints:
1 <= n <= 8 */
package RecursionAndBacktracking.Backtracking;

import java.util.*;

public class P01_GenerateParentheses {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        
        StringBuilder sb=new StringBuilder();
        List<String> ans=new ArrayList<>();

        fun(ans,sb,0,0,n);

        for(String s:ans){
            System.out.println(s);
        }
    }
    static void fun(List<String> ans, StringBuilder sb,int open, int close,int n){
        if(open==n && close==n){
            ans.add(sb.toString());
            return ;
        }
        if(open<n){
            sb.append('(');
            fun(ans,sb,open+1,close,n);
            sb.deleteCharAt(sb.length()-1);

        }
        if(close<open){
            sb.append(')');
            fun(ans,sb,open,close+1,n);
            sb.deleteCharAt(sb.length()-1);
        }
    }
}
// TC: O(n × Cn)
// SC: O(n) auxiliary space (excluding output).
// Total SC: O(n × Cn) (including output).


