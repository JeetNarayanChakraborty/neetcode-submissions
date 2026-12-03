class Solution 
{
    public String multiply(String num1, String num2) 
    {
        if(num1.equals("0") || num2.equals("0")) return "0";

        int len1=num1.length(), len2=num2.length();
        int[] resultDigits = new int[len1 + len2];

        // Multiply each digit from right to left
        for(int i=len1-1; i>=0; i--) 
        {
            int digit1 = num1.charAt(i) - '0';

            for(int j=len2-1; j>=0; j--) 
            {
                int digit2 = num2.charAt(j) - '0';
                
                int product = digit1 * digit2;
                int carryIndex = i + j;
                int currentIndex = i + j + 1;

                // Add the new product to whatever is already at the current position
                int total = product + resultDigits[currentIndex];

                // Update the current digit and push the carry forward
                resultDigits[currentIndex] = total % 10;
                resultDigits[carryIndex] += total / 10;
            }
        }

        // Convert the array into a string, skipping any leading zeros
        StringBuilder finalNumber = new StringBuilder();

        for(int digit : resultDigits) 
        {
            boolean isLeadingZero = (finalNumber.length() == 0 && digit == 0);
            if(isLeadingZero) continue;
            
            finalNumber.append(digit);
        }

        return finalNumber.toString();
    }
}
