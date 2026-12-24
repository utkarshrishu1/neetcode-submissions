class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = 0;
        for(int i = 0; i < piles.length; i++)
            max = Math.max(max, piles[i]);
        
        int left = 1, right = max;
        int k = -1;
        while(left <= right)
        {
            int mid = (left+right)/2;
            if(canEat(piles, mid, h))
            {
                k = mid;
                right = mid-1;
            }
            else
            {
                left = mid+1;
            }
        }
        return k;
    }
    public boolean canEat(int piles[], int k, int h)
    {
        long timeTaken = 0;
        for(int i = 0; i < piles.length; i++)
        {
            timeTaken += (piles[i]/k)+(piles[i]%k==0?0:1);
        }
        return timeTaken <= h;
    }
}
