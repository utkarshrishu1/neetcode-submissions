class Solution {
    public int lengthOfLongestSubstring(String s) {
        int occ[] = new int[256];
        int len = 0;
        int curr = 0;
        for(int i = 0; i < s.length(); i++)
        {
            int ch = s.charAt(i);
            if(occ[ch] == 1)
            {
                while(occ[ch] == 1)
                {
                    occ[s.charAt(i-curr)]--;
                    curr--;
                }
            }
            curr++;
            occ[ch]++;
            if(curr > len)
                len = curr;
        }
        return len;
    }
}
