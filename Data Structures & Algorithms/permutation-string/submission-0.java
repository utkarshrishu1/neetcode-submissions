class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int h1[] = new int[26];
        int h2[] = new int[26];
        int l = 0;
        for(int i = 0; i < s1.length(); i++)
        {
            h1[s1.charAt(i)-97]++;
        }
        for(int i = 0; i < s2.length(); i++)
        {
            h2[s2.charAt(i)-97]++;
            if(s1.length() == i-l+1)
            {
                boolean possible = true;
                for(int j = 0; j < 26; j++)
                {
                    if(h1[j] != h2[j])
                    {
                        possible = false;
                        break;
                    }
                }
                if(possible)
                    return true;
                h2[s2.charAt(l)-97]--;
                l++;
            }
        }
        return false;
    }
}
