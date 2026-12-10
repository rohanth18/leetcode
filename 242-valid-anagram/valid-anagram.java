class Solution {
    public boolean isAnagram(String s, String t) {
        boolean result = true;
        HashMap<Character, Integer> str1Map = new HashMap<>();

        for(int i = 0; i < s.length(); i++)
        {
            Character ch = s.charAt(i);
            if(str1Map.containsKey(ch))
            {
                Integer count = str1Map.get(ch);
                count++;
                str1Map.put(ch, count);
            }
            else
            {
                str1Map.put(ch, 1);
            }
        }

        for(int i = 0; i < t.length(); i++)
        {
            Character ch = t.charAt(i);
            if(!str1Map.containsKey(ch))
            {
                result = false;
                break;
            }
            else
            {
                Integer count = str1Map.get(ch);
                count--;
                str1Map.put(ch, count);
            }
        }
        if(result == true)
        {
            for(Character ch : str1Map.keySet())
            {
                Integer count = str1Map.get(ch);
                if(count != 0)
                {
                    result = false;
                    break;
                }
            }
        }

        return result;
    }
}