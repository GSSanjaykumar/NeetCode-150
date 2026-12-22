class Solution {

    int sum = 0;
    public int trailingZeroes(int n) {
        if(n<5)
        {
            return 0;
        }
        
        while(n/5 != 0)
        {
            sum += n /5;
            n = n/5;
        }
        return sum;
        
    }
}