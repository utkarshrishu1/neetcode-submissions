class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        for(int i = 0; i < tokens.length; i++)
        {
            String st = tokens[i];
            if(st.equals("+") || st.equals("-") || st.equals("*") || st.equals("/"))
            {
                int num1 = stack.pop();
                int num2 = stack.pop();
                if(st.equals("+"))
                    stack.push(num1+num2);
                else if(st.equals("-"))
                    stack.push(num2-num1);
                else if(st.equals("*"))
                    stack.push(num1*num2);
                else
                    stack.push(num2/num1);
            }
            else
            {
                stack.push(Integer.parseInt(st));
            }
        }
        return stack.pop();
    }
}
