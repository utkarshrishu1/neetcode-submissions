class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rl = 0, rr = matrix.length-1;
        while(rl <= rr)
        {
            int midr = (rl+rr)/2;
            if(target >= matrix[midr][0] && target <= matrix[midr][matrix[0].length-1])
            {
                int l = 0, r = matrix[0].length-1;
                while(l <= r)
                {
                    int mid = (l+r)/2;
                    if(target == matrix[midr][mid])
                        return true;
                    else if(target < matrix[midr][mid])
                    {
                        r = mid-1;
                    }
                    else
                    {
                        l = mid+1;
                    }
                }
                return false;
            }
            else if(target < matrix[midr][0])
            {
                rr = midr-1;
            }
            else
            {
                rl = midr+1;
            }
        }
        return false;
    }
}
