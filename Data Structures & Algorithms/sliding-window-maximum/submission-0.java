class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Node[] arr = new Node[nums.length];
        for(int i = 0; i < nums.length; i++)
        {
            arr[i] = new Node(i, nums[i]);
        }
        PriorityQueue<Node> pq = new PriorityQueue<>((Node n1, Node n2)->{
            if(n1.num > n2.num)
                return -1;
            else if(n1.num < n2.num)
                return 1;
            return 0;
        });
        int ans[] = new int[nums.length-k+1];
        for(int i = 0; i < k-1; i++)
            pq.add(arr[i]);
        for(int i = 0; i < ans.length; i++)
        {
            pq.add(arr[k+i-1]);
            while(pq.peek().index < i)
                pq.poll();
            ans[i] = pq.peek().num;
        }
        return ans;
    }
}
class Node{
    int index, num;
    Node(int index, int num)
    {
        this.index = index;
        this.num = num;
    }
}