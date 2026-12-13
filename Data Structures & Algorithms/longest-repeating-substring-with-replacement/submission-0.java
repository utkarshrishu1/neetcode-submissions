class Solution {
    public int characterReplacement(String s, int k) {
        int map[] = new int[26];
        int max = 0, l = 0, maxf = 0;
        for(int i = 0; i < s.length(); i++)
        {
            map[s.charAt(i)-65]++;
            if(map[s.charAt(i)-65] > maxf)
                maxf = map[s.charAt(i)-65];
            while((i-l+1)-maxf > k)
            {
                map[s.charAt(l)-65]--;
                l++;
                int newMaxF = 0;
                for(int j = 0; j < 26; j++)
                    newMaxF = Math.max(newMaxF, map[j]);
                maxf = newMaxF;
            }
            max = Math.max(max, i-l+1);
        }
        return max;
    }
}
