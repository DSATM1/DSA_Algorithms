public class Anagram
{
    static boolean isAnagram(String word1, String word2)
    {
        boolean result = true;
        if(word1.length() != word2.length())
        {
            result = false;
        }

        int freq[] = new int[26];

        String Word1 = word1.toLowerCase();
        String Word2 = word2.toLowerCase();

        for(int i = 0; i < Word1.length(); i++)
        {
            freq[Word1.charAt(i) - 'a']++;
            freq[Word2.charAt(i) - 'a']--;
        }

        for(int x : freq)
        {
            if(x != 0)
            {
                result = false;
                break;
            }
        }
        return result;
    }

    static void main(String[] args)
    {
        String w1 = "Suraj";
        String w2 = "jArus";
        boolean res = isAnagram(w1,w2);
        System.out.println(res);
    }
}
