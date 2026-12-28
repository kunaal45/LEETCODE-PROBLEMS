class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        
        int[] arr = new int[26];
        int len1 = ransomNote.length(),len2 = magazine.length();

        for(int i=0;i<len2;i++)
        {
            char ch = magazine.charAt(i);
            arr[ch-'a']++;
        }

        for(int i=0;i<len1;i++)
        {
            char ch = ransomNote.charAt(i);
            arr[ch-'a']--;

            if(arr[ch -'a']<0)
            {
                return false;
            }
        }
        return true;
        
    }
}