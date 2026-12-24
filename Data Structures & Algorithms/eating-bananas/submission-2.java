class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        double sum = 0;
        for(int i = 0; i < piles.length; i++)
            sum += piles[i];
        
        double left = 1, right = sum;
        int k = -1;
        while(left <= right)
        {
            int mid = (int)(left+right)/2;
            if(canEat(piles, (int)mid, h))
            {
                k = (int)mid;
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
        double timeTaken = 0;
        for(int i = 0; i < piles.length; i++)
        {
            timeTaken += (piles[i]/k)+(piles[i]%k==0?0:1);
        }
        return timeTaken <= h;
    }
}
