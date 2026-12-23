class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rl = 0, rr = matrix.length-1;
        while(rl <= rr)
        {
            if(target <= matrix[rl][matrix[0].length-1])
            {
                int l = 0, r = matrix[0].length-1;
                while(l <= r)
                {
                    int mid = (l+r)/2;
                    if(target == matrix[rl][mid])
                        return true;
                    else if(target < matrix[rl][mid])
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
            else if(target >= matrix[rr][0])
            {
                int l = 0, r = matrix[0].length-1;
                while(l <= r)
                {
                    int mid = (l+r)/2;
                    if(target == matrix[rr][mid])
                        return true;
                    else if(target < matrix[rr][mid])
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
            else
            {
                rl++;
                rr--;
            }
        }
        return false;
    }
}
