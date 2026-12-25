public class Regex
{
    static void main(String[] args)
    {
        // . regex - mathces any character except new line
        String text = "a";
        System.out.println("for Dot " + text.matches(".")); // any chracter matches

        // ex : 'a' is matches with regex . o/p is true
        // [abc] - regex
        // matches exactly one char from given set only one character at a time no 2 char
        System.out.println("for [abc] " + text.matches("[abc]"));

        // [abc][vz] - regex
        // first char must be a or b or c
        // second char must be v or z
        // true possible --> av, bv, cv, az, bz, cz
        // aa -> false
        // caa -> false
        System.out.println("for [abc][vz] " + text.matches("[abc][vz]"));

        // [^abc] regex -> not abc
        // except abc everything
        System.out.println("for [^abc] " + text.matches("[^abc]"));

        // [a-z 1-7] - regex
        // matches any lowercase letters
        // any digit 1 - 7
        System.out.println("for [a-z 1-7] " + text.matches("[a-z1-7]"));

        // A|B - regex
        // matches A or B
        // do not matches 'C' etc.....
        System.out.println("for A|B " + text.matches("A|B"));

        // xz - regex
        // matches exact sequence
        // do not match zx x xyz
        System.out.println("for xz " + text.matches("xz"));

    }
}
