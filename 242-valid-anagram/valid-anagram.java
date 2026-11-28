class Solution {
    public boolean isAnagram(String s, String t) {

        // s = s.toLowerCase();
        // t = t.toLowerCase();

        // s = s.replace(" ","");
        // t = t.replace(" ","");

        if(s.length() != t.length())
        {
            return false;

        }

        int[] bucket = new int[26];


        for(int i=0 ; i<s.length() ; i++)
        {
            bucket[s.charAt(i) - 'a']++;

        }

        for(int i=0 ; i<t.length() ; i++)
        {
           bucket[t.charAt(i) - 'a']--;
        }

        for(int i=0 ; i<bucket.length ; i++)
        {
            if(bucket[i]!=0)
            {
                return false;
            }
        }

        return true;
        
    }
}