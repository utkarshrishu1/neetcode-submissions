class Solution {
    public int search(int[] nums, int target) {
        int l = 0, r = nums.length-1;
        int min = 0;
        while(l<=r)
        {
            int mid = (l+r)/2;
            if(nums[mid] < nums[min])
                min = mid;
            if(nums[mid] > nums[r])
            {
                l = mid+1;
            }
            else
            {
                r = mid-1;
            }
        }
        if(target >= nums[min] && target <= nums[nums.length-1])
        {
            return find(nums, target, min, nums.length-1);
        }
        else if(min != 0 && target >= nums[0] && target <= nums[min-1])
        {
            return find(nums, target, 0, min-1);
        }
        return -1;
    }
    public int find(int nums[], int target, int l, int r)
    {
        while(l <= r)
        {
            int mid = (l+r)/2;
            if(nums[mid] == target)
                return mid;
            if(target < nums[mid])
                r = mid-1;
            else
                l = mid+1;

        }
        return -1;
    }
}
