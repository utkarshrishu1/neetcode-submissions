class Solution {
    public String minWindow(String s, String t) {
        int hash1[] = new int[123];
        for(int i = 0; i < t.length(); i++)
        {
            hash1[t.charAt(i)]++;
        }
        int st = 0;
        int hash2[] = new int[123];
        String ans = "";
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
            if(isEqual && (ans.equals("") || i-st+1 < ans.length()))
            {
                ans = s.substring(st, i+1);
            }
        }
        return ans;
    }
}