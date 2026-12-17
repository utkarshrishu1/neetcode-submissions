class Solution {
    public String minWindow(String s, String t) {
        int hash1[] = new int[123];
        for(int i = 0; i < t.length(); i++)
        {
            hash1[t.charAt(i)]++;
        }
        int st = 0;
        int hash2[] = new int[123];
        int finalSt = 0, finalEnd = 0;
        int minLen = Integer.MAX_VALUE;
        for(int i = 0; i < s.length(); i++)
        {
            hash2[s.charAt(i)]++;
            while(st <= i && hash2[s.charAt(st)] > hash1[s.charAt(st)])
            {
                hash2[s.charAt(st)]--;
                st++;
            }
            boolean isEqual = true;
            for(int j = 0; j < 123; j++)
            {
                if(hash2[j] < hash1[j])
                {
                    isEqual = false;
                    break;
                }
            }
            if(isEqual && (minLen == Integer.MAX_VALUE || i-st < finalEnd-finalSt))
            {
                finalEnd = i;
                finalSt = st;
                minLen = finalEnd-finalSt+1;
            }
        }
        if(minLen == Integer.MAX_VALUE)
            return "";
        return s.substring(finalSt, finalEnd+1);
    }
}