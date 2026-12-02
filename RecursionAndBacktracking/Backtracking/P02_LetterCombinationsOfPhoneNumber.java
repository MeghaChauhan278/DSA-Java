/*17. Letter Combinations of a Phone Number
Given a string containing digits from 2-9 inclusive, return all possible letter combinations that the 
number could represent. Return the answer in any order.
A mapping of digits to letters (just like on the telephone buttons) is given below. Note that 1 does 
not map to any letters.
Example 1: Input: digits = "23" , Output: ["ad","ae","af","bd","be","bf","cd","ce","cf"]
Example 2: Input: digits = "2"  ,  Output: ["a","b","c"]
Constraints:
1 <= digits.length <= 4
digits[i] is a digit in the range ['2', '9']. */
package RecursionAndBacktracking.Backtracking;
import java.util.*;
public class P02_LetterCombinationsOfPhoneNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        List<String> ans=new ArrayList<>();
        StringBuilder sb=new StringBuilder();
        HashMap<Character,String> map=new HashMap<>();
        map.put('2',"abc");
        map.put('3',"def");
        map.put('4',"ghi");
        map.put('5',"jkl");
        map.put('6',"mno");
        map.put('7',"pqrs");
        map.put('8',"tuv");
        map.put('9',"wxyz");
        String digits=sc.nextLine();
        fun(digits, ans, sb, map, 0);
        for(String s:ans){
            System.out.println(s);
        }
    }
    static void fun(String digits, List<String> ans,StringBuilder sb, HashMap<Character,String> map,int index){
        if(digits.length()==index){
            ans.add(sb.toString());
            return ;
        }
        String letters=map.get(digits.charAt(index));// Get letters corresponding to current digit

        // Try every letter
        for (int i = 0; i < letters.length(); i++) {    
            sb.append(letters.charAt(i));
            fun(digits, ans, sb, map, index+1);
            sb.deleteCharAt(sb.length()-1);
        }
    }
}
// Time Complexity: O(4ⁿ × n)
// Space Complexity: O(n) auxiliary space (recursion stack + StringBuilder), excluding the output list.
// - Output Space: O(4ⁿ × n)