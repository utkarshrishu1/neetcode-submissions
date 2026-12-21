class Solution {

    public String encode(List<String> strs) {
        String result = "";
        for(int i = 0; i < strs.size(); i++)
        {
            for(int j = 0; j < strs.get(i).length(); j++)
            {
                int ascii = strs.get(i).charAt(j);
                result += ascii+" ";
            }
            result += "|";
        }
        return result;
    }

    public List<String> decode(String str) 
    {
    String split[] = str.split("\\|", -1);
    List<String> result = new ArrayList<>();
    for(int i = 0; i < split.length-1; i++)
    {
        if(split[i] == "")
        {
            result.add("");
            continue;
        }
        String chars[] = split[i].trim().split(" ");
        String s = "";
        for(int j = 0; j < chars.length; j++)
        {
            int num = Integer.parseInt(chars[j]);
            s += (char)num;
        }
        result.add(s);
    }
    return result;
    }
}
