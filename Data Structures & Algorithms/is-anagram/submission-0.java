class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) 
        {
            return false;
        }

        HashMap<Character, Integer> map = new HashMap<>();
        HashMap<Character, Integer> mapt = new HashMap<>();
        for(char c : s.toCharArray())
        {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        for(char c : t.toCharArray())
        {
            mapt.put(c, mapt.getOrDefault(c, 0) + 1);
        }
        boolean ans = true;
        for(char c : map.keySet())
        {
            if(!map.get(c).equals(mapt.get(c)))
            {
                ans = false;
            }
        }
        return ans;

    }
}
