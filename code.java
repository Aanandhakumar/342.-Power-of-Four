//342. Power of Four in java..


// Given an integer n, return true if it is a power of four. Otherwise, return false.
//

class Solution {
    public boolean isPowerOfFour(int n) {
        if(n<=0) return false;
        while(n%4==0){
            n /= 4;
        }
        return n==1;
    }
}

// Time Complexity: O(log n)
// Space Complexity: O(1)