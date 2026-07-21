import java.util.*;

class Main {
        public static int longestValidSubs(String input)
        {
            Stack<Integer> container=new Stack<>();
            int maxi=0;
            container.push(-1);
            
            for(int i=0;i<input.length();i++)
            {
                if(input.charAt(i)=='(')
                {
                   container.push(i);
                }
                else
                {
                    container.pop();
                    
                    if(container.isEmpty())
                    {
                        container.push(i);
                    }
                    else
                    {
                        int len = i - container.peek();
                        if(len>maxi)
                        {
                            maxi=len;
                        }
                    }
                }
            }
            
            return maxi;
        }
        public static void main(String[] args) 
        {
        String input = ")()())";
        System.out.println(longestValidSubs(input));
         }
}
