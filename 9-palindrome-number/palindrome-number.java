class Solution {
    public boolean isPalindrome(int x) {

        int rev=0,d;
        int o_n = x;
        while(x>0)
        {
            d = x%10;
            rev = rev*10+d;
            x = x/10;
        }
        if(rev==o_n)
        {
            return true;
        }
        else
        {
            return false;
        }
        
    }
}