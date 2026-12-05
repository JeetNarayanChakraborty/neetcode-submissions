class Solution 
{
    private boolean isOperator(String token) 
    {
        return token.equals("+") || token.equals("-") || 
               token.equals("*") || token.equals("/");
    }

    private int calculate(int left, int right, String operator) 
    {
        switch (operator) 
        {
            case "+": return left + right;
            case "-": return left - right;
            case "*": return left * right;
            default:  return left / right; 
        }
    }

    public int evalRPN(String[] tokens) 
    {
        Stack<Integer> stack = new Stack<>();

        for(String token : tokens) 
        {
            if(isOperator(token)) 
            {
                // Pop the two most recent numbers (right operand comes out first)
                int right = stack.pop();
                int left = stack.pop();

                // Apply the operator and push the result back
                stack.push(calculate(left, right, token));
            } 
            
            else 
            {
                // Convert string number to integer and push
                stack.push(Integer.parseInt(token));
            }
        }

        // The final answer is the only number remaining
        return stack.pop();
    }
}








