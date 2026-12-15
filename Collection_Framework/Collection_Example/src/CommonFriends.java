import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

public class CommonFriends
{
    public static ArrayList<String> getCommonFriends(ArrayList<String>b1,ArrayList<String>b2)
    {
        ArrayList<String> commonStud = new ArrayList<>();
        for(String b1Name : b1)
        {
            if(b2.contains(b1Name))
            {
                commonStud.add(b1Name);
            }
        }
        return commonStud;
    }

    public static ArrayList<String> getCommonFriendsFast(ArrayList<String>b1,ArrayList<String>b2)
    {
        ArrayList<String> commonStud = new ArrayList<>();
        HashSet<String> b1NameSet = new HashSet<>();

        for(String b1Name : b1)
        {
            b1NameSet.add(b1Name.toLowerCase());
        }

        for(String name : b2)
        {
            if(b1NameSet.contains(b2))
                commonStud.add(name);
        }
        return commonStud;
    }

    public static ArrayList<String> getCommonFriendsFast2X(ArrayList<String>b1,ArrayList<String>b2)
    {
        ArrayList<String> commonStud = new ArrayList<>();
        HashMap<String, Integer> l1 = new HashMap<>();

        for(String lname : b1)
        {
            l1.put(lname.toLowerCase(), 1);
        }

        for(String l2Name : b2)
        {
            if(l1.containsKey(l2Name.toLowerCase()))
            {
                commonStud.add(l2Name.toLowerCase());
            }
        }
        return commonStud;
    }


    public static void main(String[] args)
    {
        ArrayList<String> b1 = new ArrayList<>();
        b1.add("Suraj");
        b1.add("Sid");
        b1.add("Swaroop");
        b1.add("BalaK");

        ArrayList<String> b2 = new ArrayList<>();
        b2.add("Sunil");
        b2.add("Anil");
        b2.add("Suraj");
        b2.add("MVPSM");

//        System.out.println(b1);
//        System.out.println(b2);

        ArrayList<String> commonStud = getCommonFriends(b1,b2);
        System.out.println("Common Student : " + commonStud);
        System.out.println("Common Students :"+getCommonFriendsFast(b1,b2));
        System.out.println(getCommonFriendsFast2X(b1,b2));
    }
}

// find duplicate values in array in HM and HS
// WAF to find if array has two numbers that add to a target sum using HM ad HS
// WAF which taks integer array and 3 values a,b,c and find if therer are 3 numbers
// such that they satisify the conditiobn a+b = c;
// solve the anagram problem using HM