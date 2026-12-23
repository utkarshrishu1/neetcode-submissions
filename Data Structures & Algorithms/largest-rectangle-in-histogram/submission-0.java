class Solution {
    public int largestRectangleArea(int[] heights) {
        int left[] = new int[heights.length];
        int right[] = new int[heights.length];
        Stack<Integer> stack = new Stack<>();
        for(int i = 0; i < heights.length; i++)
        {
            left[i] = 0;
            while(!stack.isEmpty() && heights[stack.peek()] >= heights[i])
            {
                stack.pop();
            }
            if(!stack.isEmpty())
            {
                left[i] = stack.peek()+1;
            }
            stack.push(i);
        }
        stack.clear();
        for(int i = heights.length-1; i >= 0; i--)
        {
            right[i] = heights.length-1;
            while(!stack.isEmpty() && heights[stack.peek()] >= heights[i])
            {
                stack.pop();
            }
            if(!stack.isEmpty())
            {
                right[i] = stack.peek()-1;
            }
            stack.push(i);
        }
        int maxArea = 0;
        for(int i = 0; i < heights.length; i++)
        {
            int area = (right[i]-left[i]+1)*heights[i];
            if(area > maxArea)
                maxArea = area;
        }
        return maxArea;
    }
}
