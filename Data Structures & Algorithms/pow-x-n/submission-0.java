class Solution 
{
    public double myPow(double x, int n) 
    {
        long N=n; // Avoid int overflow for -2^31
        
        if(N < 0) 
        {
            x = 1 / x; // Invert base for negative power
            N = -N;
        }

        double result = 1.0;
        double currentProduct = x;

        while(N > 0) 
        {
            if(N % 2 == 1) 
            {
                result *= currentProduct; // Odd power: multiply into result
            }
            
            currentProduct *= currentProduct; // Square the base
            N /= 2;                           // Halve the power
        }

        return result;
    }
}



