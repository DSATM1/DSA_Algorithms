import java.util.HashMap;

public class AnagramHashMap
{
    static boolean isAnagram(String str1, String str2)
    {
        // for all questions where we get asked to find if the input is
        // palindrome anagram equals or etc.. better to start with a +ve intent
        // result and write algorithms for the -ve scenario or violation of the property
        boolean result = true;
        HashMap<Character, Integer> str1map = new HashMap<>();
        HashMap<Character, Integer> str2Map = new HashMap<>();
        for(int i = 0; i < str1.length(); i++)
        {
            Character ch = str1.charAt(i);
            if(str1map.containsKey(ch))
            {
                Integer count = str1map.get(ch);
                count++;
                str1map.put(ch,count);
            }
            else
            {
                str1map.put(ch, 1);
            }

        }
        for(Character ch : str1map.keySet())
        {
            System.out.println(ch + " " + str1map.get(ch));
        }
        for(int i = 0 ; i< str2.length();i++)
        {
            Character ch = str2.charAt(i);
            if(!str1map.containsKey(ch))
            {
                result = false;
                return result;
            }
            else
            {
                Integer count = str1map.get(ch);
                count--;
                str1map.put(ch, count);
            }
        }
        // check if all the key havew 0 elements
        for(Character ch : str1map.keySet())
        {
            Integer count = str1map.get(ch);
            if(count != 0)
            {
                result = false;
                break;
            }
        }
        return result;
    }
    static void main(String[] args) {
        String str1 = "auraj";
        String str2 = "jarua";
        System.out.println("Is the Strings are Anagram : " + isAnagram(str1,str2));
    }
}
