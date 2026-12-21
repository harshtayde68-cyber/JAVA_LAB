package LAB_18;

import java.util.Stack;

public class Q2 {
    class Solution {
    public String reverse(String s){
        
     Stack<Character> st = new Stack<>();
      for(int i = 0; i< s.length(); i++){
      
       char ch = s.charAt(i); 
       st.push(ch);
       }
       
       String ans = ""; 
       while(!st.empty())
       {
           
       ans += st.pop();       }

       return ans;

    }
}
}
