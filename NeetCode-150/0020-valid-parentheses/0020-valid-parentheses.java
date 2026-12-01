import java.util.*;
class Solution {
    public boolean isValid(String s) {

        Deque<Character> stack = new ArrayDeque<>();

        for(char c : s.toCharArray())
        {
            if(c=='(' || c == '{' || c == '[')
            {
                stack.push(c);
            }
            
            else
            {
                if(stack.isEmpty()==true)
                {
                    return false;
                }

                char top = stack.peek();

                if(c==')' && top!= '(' || c=='}' && top!='{' || c==']' && top!='[' )
                   {
                    return false;
                   }
                stack.pop();

            }
        }

         if(stack.isEmpty()==true)
            {
                return true;
            }
            return false;
        
    }
}